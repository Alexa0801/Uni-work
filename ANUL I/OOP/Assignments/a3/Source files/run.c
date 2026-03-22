#define _CRTDBG_MAP_ALLOC
#include <stdio.h>
#include "ui.h"
#include "service.h"
#include "repository.h"
#include <crtdbg.h>

int main()
{
    _CrtSetDbgFlag(_CRTDBG_ALLOC_MEM_DF | _CRTDBG_LEAK_CHECK_DF);
    Repository repo = createRepository();
    Service service = createService(&repo);
    ui(&repo, &service);
    //int* ptr = (int*)malloc(10 * sizeof(int));
    if (!_CrtDumpMemoryLeaks()) {  // Returns FALSE (0) if no leaks
        printf("No memory leaks detected!\n");
    }
    else {
        printf("Memory leaks detected!\n");
    }
    return 0;
}