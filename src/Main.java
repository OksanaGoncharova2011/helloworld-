//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    System.out.println( " Hello world!");


   var liftingCapacity = 50 ;
   var stuffWeight = 20 ;
   var capacityLeft = liftingCapacity - stuffWeight;
   System.out.println(" Еще можно положить " + capacityLeft + " кг вещей ");


   var appleWeight = 2 ;
   var orangesWeight = 3 ;
   var fruitWeight = appleWeight + orangesWeight ;
   System.out.println( " Общий вес фруктов " + fruitWeight + " кг ");

   var meatWeight = 4 ;
   var waterWeight = 5 ;
   var tomatoesWeight = 2 ;
   var cucumbersWeight = 2 ;
   var peppersWeight = 2 ;
   var zucchiniWeight = 2 ;
   var vegetablesWeight = tomatoesWeight + cucumbersWeight + peppersWeight + zucchiniWeight ;
   var productsWeight = vegetablesWeight + fruitWeight + waterWeight + meatWeight ;
   System.out.println( " Общий вес продуктов " + productsWeight + " кг! " ) ;

   var liftWeight = liftingCapacity - stuffWeight - productsWeight ;
   System.out.println( " Места осталось " + liftWeight + " кг! ");

   productsWeight = productsWeight * 2 ;
   System.out.println( " теперь вес продуктов " + productsWeight);

   liftWeight = liftingCapacity - stuffWeight - productsWeight ;
   System.out.println( " Теперь места осталось " + liftWeight + " кг! ");

   var overload = ( stuffWeight + productsWeight ) % liftingCapacity ;
   System.out.println( " Перегруз на " + overload + " кг!" );

   var productsInOneCar = productsWeight / 2 ;
   System.out.println( " Продуктов в одной машине теперь " + productsInOneCar + " кг!" );




    }

