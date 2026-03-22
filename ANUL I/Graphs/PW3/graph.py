import copy
import heapq
from collections import defaultdict, deque


class Graph:

    """
    constructor of the graph
    each graph has a number of vertices and a number of edges (ints)
    incoming edges, outgoing edges and costs are represented as dictionaries as follows:
    -incomingEdges - key = vertex, values = list of vertices that have an incoming edge to the key
    -outgoingEdges - key = vertex, values = list of vertices that have an outgoing edge to the key
    -costs - key = tuple of 2 vertices, representing an edge, values = the cost for the edge (x, y)
    """
    def __init__(self, noOfVertices, noOfEdges):
        self.__noOfVertices = noOfVertices
        self.__noOfEdges = noOfEdges

        self.__incomingEdges = {}
        self.__outgoingEdges = {}
        self.__costs = {}

        for i in range(noOfVertices):
            self.__incomingEdges[i] = []
            self.__outgoingEdges[i] = []

    @property
    def numberOfVertices(self):
        return self.__noOfVertices

    @property
    def numberOfEdges(self):
        return self.__noOfEdges

    @property
    def incomingEdges(self):
        return self.__incomingEdges

    @property
    def outgoingEdges(self):
        return self.__outgoingEdges

    @property
    def costs(self):
        return self.__costs

    def setNoOfVertices(self, noOfVertices):
        self.__noOfVertices = noOfVertices

    def setNoOfEdges(self, noOfEdges):
        self.__noOfEdges = noOfEdges

    def setIncomingEdges(self, incomingEdges):
        self.__incomingEdges = incomingEdges

    def setOutgoingEdges(self, outgoingEdges):
        self.__outgoingEdges = outgoingEdges

    def setCosts(self, costs):
        self.__costs = costs

    # O(1)
    def addEdge(self, x, y, cost):
        if x not in self.__outgoingEdges.keys() or y not in self.__outgoingEdges.keys():
            return False
        self.__outgoingEdges[x].append(y)
        self.__incomingEdges[y].append(x)
        self.__costs[(x, y)] = cost
        self.__noOfEdges += 1
        return True

    # O(n)
    # Vertex and edge parsers - Iterators
    def parseVertices(self):
        vertices = list(self.__outgoingEdges.keys())
        for v in vertices:
            yield v
    #O(n)
    def parseInboundEdges(self, vertex):
        for y in self.__incomingEdges[vertex]:
            yield y

    #O(n)
    def parseOutboundEdges(self, vertex):
        for y in self.__outgoingEdges[vertex]:
            yield y
    #O(n)
    def parseCost(self):
        keys = list(self.__costs.keys())
        for key in keys:
            yield key

    # Vertex and edge manipulation methods
    #O(1)
    def addVertex(self, vertex):
        # Adds a vertex if it doesn't already exist
        if vertex in self.__outgoingEdges.keys() and vertex in self.__incomingEdges.keys():
            return False
        self.__outgoingEdges[vertex] = []
        self.__incomingEdges[vertex] = []
        self.__noOfVertices += 1
        return True

    #O(n)
    def removeVertex(self, vertex):
        # Removes a vertex and its related edges
        if vertex not in self.__outgoingEdges.keys() and vertex not in self.__incomingEdges.keys():
            return False

        # Process removals for both incoming and outgoing edges
        for v in list(self.__outgoingEdges.keys()):
            if vertex in self.__outgoingEdges[v]:
                self.__outgoingEdges[v].remove(vertex)
        for v in list(self.__incomingEdges.keys()):
            if vertex in self.__incomingEdges[v]:
                self.__incomingEdges[v].remove(vertex)

        # Remove the vertex itself
        self.__outgoingEdges.pop(vertex, None)
        self.__incomingEdges.pop(vertex, None)

        # Adjust costs and edges count
        for key in list(self.__costs.keys()):
            if key[0] == vertex or key[1] == vertex:
                self.__costs.pop(key)
                self.__noOfEdges -= 1

        self.__noOfVertices -= 1
        return True

    #O(1)
    def removeEdge(self, x, y):
        # Removes an edge between two vertices
        if x not in self.__outgoingEdges.keys() or y not in self.__outgoingEdges.keys():
            return False
        self.__outgoingEdges[x].remove(y)
        self.__incomingEdges[y].remove(x)
        self.__costs.pop((x, y))
        self.__noOfEdges -= 1
        return True

    # Graph analysis methods

    #O(1)
    def inDegree(self, vertex):
        # Returns the in-degree of a vertex
        if vertex not in self.__incomingEdges.keys():
            return -1
        return len(self.__incomingEdges[vertex])

    #O(1)
    def outDegree(self, vertex):
        # Returns the out-degree of a vertex
        if vertex not in self.__outgoingEdges.keys():
            return -1
        return len(self.__outgoingEdges[vertex])

    #O(1)
    def findIfEdge(self, x, y):
        # Checks if there is an edge from x to y and returns its cost if it exists
        if x in self.__incomingEdges[y]:
            return self.__costs[(x, y)]
        if y in self.__outgoingEdges[x]:
            return self.__costs[(x, y)]
        return False

    #O(1)
    def changeCost(self, x, y, new_cost):
        # Changes the cost of an existing edge
        if (x, y) not in self.__costs.keys():
            return False
        self.__costs[(x, y)] = new_cost
        return True

    #O(n)
    def copyGraph(self):
        return copy.deepcopy(self)

    #O(V+E)
    def backwardBfsShortestPath(self, start, end):
        """
        Finds the shortest path in the graph using backward BFS.

        :param start: The starting vertex.
        :param end: The ending vertex.
        :return: A list representing the shortest path from start to end, or None if no path exists.
        """
        if start == end:
            return [start]

        # Reverse the graph for backward BFS
        reversedGraph = defaultdict(list)
        for vertex in self.parseVertices():
            for neighbor in self.parseOutboundEdges(vertex):
                reversedGraph[neighbor].append(vertex)

        # Perform BFS from the end vertex
        queue = deque([end])
        visited = {end}
        parent = {end: None}

        while queue:
            current = queue.popleft()

            for neighbor in reversedGraph[current]:
                if neighbor not in visited:
                    visited.add(neighbor)
                    parent[neighbor] = current
                    queue.append(neighbor)

                    # Stop if we reach the start vertex
                    if neighbor == start:
                        break

        # Reconstruct the path from start to end
        if start not in parent:
            return None  # No path exists

        path = []
        current = start
        while current is not None:
            path.append(current)
            current = parent[current]

        return path

    #O((V+E)*log(V))
    def backwardDijkstra(self, start, end):
        """
        Finds the lowest cost walk between two vertices using a backwards Dijkstra algorithm.

        :param start: The starting vertex.
        :param end: The ending vertex.
        :return: A tuple (path, cost) where path is the list of vertices in the walk, and cost is the total cost.
        """
        # Reverse the graph
        reversedGraph = defaultdict(list)
        for vertex in self.parseVertices():
            for neighbor in self.parseOutboundEdges(vertex):
                reversedGraph[neighbor].append((vertex, self.__costs[(vertex, neighbor)]))

        # Priority queue for Dijkstra
        pq = []
        heapq.heappush(pq, (0, end))  # (cost, vertex)
        costs = {v: float('inf') for v in self.__incomingEdges.keys()}
        costs[end] = 0
        predecessors = {v: None for v in self.__incomingEdges.keys()}

        while pq:
            currentCost, currentVertex = heapq.heappop(pq)

            if currentVertex == start:
                break

            for neighbor, weight in reversedGraph[currentVertex]:
                newCost = currentCost + weight
                if newCost < costs[neighbor]:
                    costs[neighbor] = newCost
                    predecessors[neighbor] = currentVertex
                    heapq.heappush(pq, (newCost, neighbor))

        # Reconstruct the path
        if costs[start] == float('inf'):
            return None, float('inf')  # No path exists

        path = []
        current = start
        while current is not None:
            path.append(current)
            current = predecessors[current]

        return path, costs[start]