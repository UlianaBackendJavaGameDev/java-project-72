setup:
	./gradlew installDist

build: setup

render-start:
	./build/install/app/bin/app


# проверка готовит приложение к тестам
setup: build-css
	./gradlew installDist

# образ на render собирается этой целью
build: setup

build-css:
	npm ci
	npm run build:css