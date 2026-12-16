cmake_minimum_required(VERSION 3.22.1)
project("ndkstarter")

add_library(ndkstarter SHARED
    native-lib.cpp
)

find_library(log-lib log)
target_link_libraries(ndkstarter ${log-lib})
