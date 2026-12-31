FROM node:24-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm ci --fetch-retries=10 --fetch-retry-maxtimeout=120000 --fetch-timeout=600000
COPY . .
RUN sed -i 's#http://localhost:8080#http://192.168.33.10:8089#g' src/app/services/*.ts
RUN npm run build

FROM nginx:alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /app/dist/frontend/browser /usr/share/nginx/html
