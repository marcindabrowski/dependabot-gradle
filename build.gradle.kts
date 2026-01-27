plugins {
    id("java-library")
}

tasks.wrapper {
    networkTimeout = 20000
}
