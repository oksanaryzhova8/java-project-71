.PHONY: build install run-dist lint test

build:
	bash -c "./gradlew clean build"

install:
	bash -c "./gradlew clean install"

run-dist:
	bash -c "./build/install/app/bin/app"

lint:
	bash -c "./gradlew spotlessCheck"

test:
	bash -c "./gradlew test"