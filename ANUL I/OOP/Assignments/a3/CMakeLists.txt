cmake_minimum_required(VERSION 3.29)
project(a3 C)

set(CMAKE_C_STANDARD 11)

add_executable(a3 main.c
        "Header files/domain.h"
        "Header files/operation.h"
        "Source files/domain.c"
        "Source files/ui.c"
        "Header files/service.h"
        "Header files/tests.h"
        "Header files/ui.h"
        "Source files/operation.c")
