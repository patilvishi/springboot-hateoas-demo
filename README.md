# Spring Boot HATEOAS

## 🔹 What is HATEOAS?
HATEOAS (Hypermedia as the Engine of Application State) enriches REST responses with **links** that guide clients on possible next actions.

Example:
```json
{
  "id": 1,
  "title": "Spring Boot in Action",
  "author": "Craig Walls",
  "_links": {
    "self": { "href": "http://localhost:8080/books/1" },
    "all-books": { "href": "http://localhost:8080/books" }
  }
}
