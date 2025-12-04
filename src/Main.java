//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    /*
Transport [] transports = new Transport[3];
transports [0]= new Transport();
transports [1] =new Car();
transports [2]= new Boat();
for(Transport transport : transports){
    transport.move();
}*/
Animal[] animals = new Animal[2];
animals[0] =new Dog();
animals[1] =new Cat();

animals[0].name="Машка";
animals[1].name="Васька";

for(Animal animal : animals){
    animal.info();
    animal.sound();
}




}
