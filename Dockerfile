FROM php:8.6-apache-trixie

RUN a2enmod headers
RUN apt-get update
