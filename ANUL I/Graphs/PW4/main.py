from random import randint

from graph import Graph

def writeGraphToFile(graph, filename):
    """
    Writes a graph to a file
    :param graph: the graph to be written
    :param filename: the name of the file in which we write the graph
    :return:
    """
    file = open(filename, "w")
    if (graph.numberOfEdges and graph.numberOfVertices):
        file.write(str(graph.numberOfVertices) + " " + str(graph.numberOfEdges) + "\n")
        if len(graph.costs) == 0 and len(graph.incomingEdges) == 0 and len(graph.outgoingEdges) == 0:
            raise ValueError("Graph is empty")
        for key in graph.costs.keys():
            file.write(str(key[0]) + " " + str(key[1]) + " " + str(graph.costs[key]) + "\n")
    else:
        firstLine = 'We cannot create this graph' + '\n'
        file.write(firstLine)
    file.close()

def readModifiedGraphFromFile(filename):
    pass

def readGraphFromFile(filename):
    """
    Reads a graph from a file
    :param filename:
    :return:
    """
    file = open(filename, "r")
    line = file.readline()
    line = line.strip()
    vertices, edges = line.split(' ')
    graph = Graph(int(vertices), int(edges))
    line = file.readline().strip()
    while len(line) > 0:
        line = line.split(' ')
        if len(line) == 1:
            graph.incomingEdges[int(line[0])] = []
            graph.outgoingEdges[int(line[0])] = []
        elif len(line) == 3:
            graph.incomingEdges[int(line[1])].append(int(line[0]))
            graph.outgoingEdges[int(line[0])].append(int(line[1]))
            graph.costs[(int(line[0]), int(line[1]))] = int(line[2])
        line = file.readline().strip()
    file.close()
    return graph

class UI:
    def __init__(self):
        self._graphs = []
        self._current = None

    def generateRandom(self, vertices, edges):
        """
        Generates a random graph
        :param vertices: no of vertices
        :param edges: no of edges
        :return: a graph
        """
        graph = Graph(vertices, 0)
        i = 0
        while i < edges:
            x = randint(0, vertices - 1)
            y = randint(0, vertices - 1)
            cost = randint(0, 500)
            if graph.addEdge(x, y, cost):
                i += 1
        return graph

    def addEmptyGraph(self):
        """
        Adds an empty graph
        :return:
        """
        if self._current is None:
            self._current = 0
        graph = Graph(0, 0)
        self._graphs.append(graph)
        self._current = len(self._graphs) - 1

    def createRandomGraphUi(self):
        """
        Creates a random graph
        :return:
        """
        vertices = int(input("Enter the number of vertices: "))
        edges = int(input("Enter the number of edges: "))
        if edges > vertices * vertices:
            graph = Graph(0, 0)
            print("Too many edges!")
        else:
            graph = self.generateRandom(vertices, edges)
        if self._current is None:
            self._current = 0
        self._graphs.append(graph)
        self._current = len(self._graphs) - 1

    def switchGraphUi(self):
        """
        Switches the current graph
        :return:
        """
        print("You are on the graph number: {}".format(self._current))
        print("Available graphs: from 0 - {}".format(str(len(self._graphs) - 1)))
        number = int(input("Enter the graph number you want to switch to: "))
        if not 0 <= number < len(self._graphs):
            raise ValueError("Graph number is out of range")
        self._current = number

    def getNumberOfVerticesUi(self):
        """
        Prints the number of vertices
        :return:
        """
        print("The number of vertices is: {}.".format(self._graphs[self._current].numberOfVertices))

    def getNumberOfEdgesUi(self):
        """
        Prints the number of edges
        :return:
        """
        print("The number of edges is: {}.".format(self._graphs[self._current].numberOfEdges))

    def listAllOutbound(self):
        """
        Lists all the outbound edges of the graph
        :return:
        """
        for x in self._graphs[self._current].parseVertices():
            line = str(x) + " :"
            for y in self._graphs[self._current].parseOutboundEdges(x):
                line = line + " " + str(y)
            print(line)

    def listOutbound(self):
        """
        Lists the outbound edges of a given vertex
        :return:
        """
        vertex = int(input("Enter the vertex: "))
        line = str(vertex) + " :"
        if vertex not in self._graphs[self._current].parseVertices():
            raise ValueError("Cannot list outbound of this vertex, it does not exist!")
        for y in self._graphs[self._current].parseOutboundEdges(vertex):
            line = line + " " + "({}, {})".format(str(vertex), str(y))
        print(line)

    def listAllInbound(self):
        """
        Lists all the inbound edges of the graph
        :return:
        """
        for x in self._graphs[self._current].parseVertices():
            line = str(x) + " :"
            for y in self._graphs[self._current].parseInboundEdges(x):
                line = line + " " + str(y)
            print(line)

    def listInbound(self):
        """
        Lists the inbound edges of a given vertex
        :return:
        """
        vertex = int(input("Enter the vertex: "))
        line = str(vertex) + " :"
        if vertex not in self._graphs[self._current].parseVertices():
            raise ValueError("Cannot list inbound of this vertex, it does not exist!")
        for y in self._graphs[self._current].parseInboundEdges(vertex):
            line = line + " " + "({}, {})".format(str(y), str(vertex))
        print(line)

    def listAllCosts(self):
        """
        Lists all the edges and their costs
        :return:
        """
        for key in self._graphs[self._current].parseCost():
            line = "({}, {})".format(key[0], key[1]) + " :" + str(self._graphs[self._current].costs[key])
            print(line)

    def parseAllVertices(self):
        """
        Parses all the vertices
        :return:
        """
        for vertex in self._graphs[self._current].parseVertices():
            print("{}".format(vertex))

    def addVertexUi(self):
        """
        Adds a vertex
        :return:
        """
        vertex = int(input("Enter the new vertex: "))
        added = self._graphs[self._current].addVertex(vertex)
        if added:
            print("Vertex added successfully!")
        else:
            print("Cannot add this vertex, it already exists!")

    def deleteVertexUi(self):
        """
        Deletes a vertex
        :return:
        """
        vertex = int(input("Enter the vertex to be deleted: "))
        deleted = self._graphs[self._current].removeVertex(vertex)
        if deleted:
            print("Vertex deleted successfully!")
        else:
            print("Cannot delete this vertex, it does not exist!")

    def addEdgeUi(self):
        """
        Adds an edge
        :return:
        """
        print("Add an edge (an edge is (x, y))")
        vertexX = int(input("Enter x = "))
        vertexY = int(input("Enter y = "))
        cost = int(input("Enter the cost of the edge: "))
        added = self._graphs[self._current].addEdge(vertexX, vertexY, cost)
        if added:
            print("Edge added successfully!")
        else:
            print("Cannot add this edge, it already exists!")

    def removeEdgeUi(self):
        """
        Removes an edge
        :return:
        """
        print("Remove an edge (an edge is (x, y))")
        vertexX = int(input("Enter x = "))
        vertexY = int(input("Enter y = "))
        deleted = self._graphs[self._current].removeEdge(vertexX, vertexY)
        if deleted:
            print("Edge deleted successfully!")
        else:
            print("Cannot remove this edge, it does not exist!")

    def modifyCostUi(self):
        """
        Modifies the cost of an edge
        :return:
        """
        print("Modify the cost of an edge (an edge is (x, y))")
        vertexX = int(input("Enter x = "))
        vertexY = int(input("Enter y = "))
        cost = int(input("Enter the cost of the edge: "))
        changed = self._graphs[self._current].changeCost(vertexX, vertexY, cost)
        if changed:
            print("Cost modified successfully!")
        else:
            print("Cannot modify the cost, the edge does not exist!")

    def getInDegreeUi(self):
        """
        Gets the in degree of a vertex
        :return:
        """
        vertex = int(input("Enter the vertex:"))
        degree = self._graphs[self._current].inDegree(vertex)
        if degree == -1:
            print("The vertex does not exist!")
        else:
            print("The in degree of the vertex {} is {}.".format(vertex, degree))

    def getOutDegreeUi(self):
        """
        Gets the out degree of a vertex
        :return:
        """
        vertex = int(input("Enter the vertex:"))
        degree = self._graphs[self._current].outDegree(vertex)
        if degree == -1:
            print("The vertex does not exist!")
        else:
            print("The out degree of the vertex {} is {}.".format(vertex, degree))

    def checkIfEdgeUi(self):
        """
        Checks if there is an edge between two vertices
        :return:
        """
        vertexX = int(input("Enter x = "))
        vertexY = int(input("Enter y = "))
        edge = self._graphs[self._current].findIfEdge(vertexX, vertexY)
        if edge is not False:
            print("({}, {}) is an edge and its cost is {}!".format(vertexX, vertexY, edge))
        else:
            print("({}, {}) is not an edge!".format(vertexX, vertexY))

    def copyCurrentGraphUi(self):
        """
        Makes a copy of the current graph
        :return:
        """
        copy = self._graphs[self._current].copyGraph()
        self._graphs.append(copy)

    def readGraphFromFileUi(self):
        """
        Reads a graph from a file
        :return:
        """
        filename = input("Enter the name of the file: ")
        if self._current is None:
            self._current = 0
        graph = readGraphFromFile(filename)
        self._graphs.append(graph)
        self._current = len(self._graphs) - 1

    def writeGraphToFileUi(self):
        """
        Writes the graph to a file
        :return:
        """
        currentGraph = self._graphs[self._current]
        outputFile = "output" + str(self._current) + ".txt"
        writeGraphToFile(currentGraph, outputFile)

    def readModifiedGraphFromFileUi(self):

        """
        Reads a modified graph from a file
        :return:
        """
        filename = input("Enter the name of the file: ")
        if self._current is None:
            self._current = 0
        graph = readModifiedGraphFromFile(filename)
        self._graphs.append(graph)
        self._current = len(self._graphs) - 1

    # def writeModifiedGraphToFileUi(self):
    #     """
    #     Writes the modified graph to a file
    #     :return:
    #     """
    #     currentGraph = self._graphs[self._current]
    #     outputFile = "graphModif" + str(self._current) + ".txt"
    #     writeGraphToFile(currentGraph, outputFile)

    def backwardBfsShortestPathUI(self):
        """
        Finds the shortest path in the graph using backward BFS.
        :return:
        """
        start = int(input("Enter the starting vertex: "))
        end = int(input("Enter the ending vertex: "))
        path = self._graphs[self._current].backwardBfsShortestPath(start, end)
        if path is None:
            print("No path exists from {} to {}.".format(start, end))
        else:
            print("Shortest path from {} to {}: {}".format(start, end, " -> ".join(map(str, path))))
            print("Length of the path: {}".format(len(path) - 1))

    def backwardDijkstraUI(self):
        """
        Finds the lowest cost walk between the given vertices using backward Dijkstra.
        :return:
        """
        start = int(input("Enter the starting vertex: "))
        end = int(input("Enter the ending vertex: "))
        path = self._graphs[self._current].backwardDijkstra(start, end)
        length = len(path) - 1
        if path is None:
            print("No path exists from {} to {}.".format(start, end))
        else:
            print("Lowest cost walk from {} to {}: {}".format(start, end, " -> ".join(map(str, path))))

    def solutionForPw4(self):
        g = Graph(0, 0)
        g.readFromFile("input.txt")
        g.writeToFile("outputGraph.txt")

        if g.isDag():
            print("The graph is a DAG.\n")

            topo = g.topologicalSort()
            print("Topological Sort Order:", topo)

            earliest, latest, total_time, critical = g.computeActivityTimes()

            print("\nActivity Start Times:")
            for i in range(len(earliest)):
                print(f"Activity {i}: Earliest = {earliest[i]}, Latest = {latest[i]}")

            print(f"\nTotal project duration: {total_time}")
            print("\nCritical Activities (edges):")
            for u, v in critical:
                print(f"{u} -> {v} (duration = {g.costs[(u, v)]})")
        else:
            print("The graph is not a DAG. Cannot proceed with scheduling.")

    def minVertexColoringUi(self):
        """
        Finds the minimum vertex coloring of the current graph.
        :return:
        """
        if self._current is None:
            raise ValueError("No graph is currently loaded.")

        graph = self._graphs[self._current]

        minColors, coloring = graph.minVertexColoring()

        if coloring is None:
            print("The graph cannot be colored.")
        else:
            print(f"Minimum number of colors needed: {minColors}")
            print(f"Coloring: {coloring}")


    def printMenu(self):
        """
        Prints the menu
        :return:
        """
        print("0. Exit")
        # print("1. Create a random graph with specified number of vertices and edges")
        # print("2. Read the graph from a text file")
        # print("3. Write the graph in a text file")
        # print("4. Switch the graph")
        # print("5. Add an empty graph")
        # print("6️. Get the number of vertices")
        # print("7️. Get the number of edges")
        # print("8. Get the in degree of a vertex")
        # print("9️. Get the out degree of a vertex")
        # print("10. Parse all the vertices")
        # print("11. Add a vertex")
        # print("12. Remove a vertex")
        # print("13. Add an edge")
        # print("14. Remove an edge")
        # print("15. Modify the cost of an edge")
        # print("16. List the outbound edges of a given vertex")
        # print("17 List all outbound vertices of the graph")
        # print("18. List the inbound edges of a given vertex")
        # print("19. List all inbound vertices of the graph")
        # print("20. List the edges and their costs")
        # print("21. Check if there is an edge between two given vertices")
        # print("22. Make a copy of the graph")
        # print("23. Find the shortest path in the graph using backward BFS")
        # print("24. Find the lowest cost walk between the given vertices using backward Dijkstra")
        # print("23. Write the modified graph in a text file")
        print("25.Perform solution for pw4")
        print("26. Min vertex coloring")

    def start(self):
        self.addEmptyGraph()
        print("The current graph is an empty graph")
        commands = {"1": self.createRandomGraphUi,
                    "2": self.readGraphFromFileUi,
                    "3": self.writeGraphToFileUi,
                    "4": self.switchGraphUi,
                    "5": self.addEmptyGraph,
                    "6": self.getNumberOfVerticesUi,
                    "7": self.getNumberOfEdgesUi,
                    "8": self.getInDegreeUi,
                    "9": self.getOutDegreeUi,
                    "10": self.parseAllVertices,
                    "11": self.addVertexUi,
                    "12": self.deleteVertexUi,
                    "13": self.addEdgeUi,
                    "14": self.removeEdgeUi,
                    "15": self.modifyCostUi,
                    "16": self.listOutbound,
                    "17": self.listAllOutbound,
                    "18": self.listInbound,
                    "19": self.listAllInbound,
                    "20": self.listAllCosts,
                    "21": self.checkIfEdgeUi,
                    "22": self.copyCurrentGraphUi,
                    "23": self.backwardBfsShortestPathUI,
                    "24": self.backwardDijkstraUI,
                    "25":self.solutionForPw4,
                    "26": self.minVertexColoringUi,
                    }
        while True:
            try:
                self.printMenu()
                option = input("Enter a command from the menu: \n")
                if option == "0":
                    break
                elif option in commands:
                    commands[option]()
                    self.writeGraphToFileUi()
                else:
                    print("Enter a valid command\n")
            except Exception as e:
                print(str(e))

UI().start()
