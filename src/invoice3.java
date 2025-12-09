public class invoice3 {
    public static void main(String[] args) {
        int [] quantity = {4, 10, 9, 10};
        String [] itemDetails = { "pencil" ,"duster" ,"pens", "crayon"};
        Double [] unitPrice = {20.0, 50.0, 30.0, 80.0};
        Double [] amount = {quantity[0] * unitPrice[0], quantity[1] * unitPrice[1], quantity[2] * unitPrice[2],  quantity[3] * unitPrice[3], };

//        System.out.println("Qty");
//            for(int index1=0; index1<quantity.length; index1++){
//                System.out.println(quantity[index1]);
//            }
//        System.out.println("\t\t");
//        System.out.print("Item details");
//            for(int index2=0; index2<itemDetails.length; index2++){
//                System.out.println(itemDetails[index2]);
//            }
//        System.out.println("Unit price");
//        for(int index=0; index<amount.length; index++) {
//            System.out.println(amount[index]);
//        }
//
//        for(int index1=0; index1<quantity.length &index1<itemDetails.length &index1<amount.length; index1++){
//            System.out.println(quantity[index1] + "\t\t " + itemDetails[index1] + "\t\t" + amount[index1]);
//        }

        System.out.println("Qty" + "\t\t" + "Item Details" +"\t\t" + "Unit Price" + "\t\t");
        for(int index1=0; index1<quantity.length && index1<itemDetails.length &&index1<amount.length; index1++){

            System.out.println(quantity[index1] + "\t\t " +itemDetails[index1] + "\t\t\t\t" + amount[index1]);
        }

    }
}
