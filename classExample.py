class Person:
    # Constructor (runs when we create an object)
    def _init_(self, name):
        self.name = name  # Store the name in the object

    # Method to greet
    def greet(self):
        print(f"Hello, my name is {self.name}.")

# Create an object of Person
person = Person("Alice")

# Call the greet method
person.greet()