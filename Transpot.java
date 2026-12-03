class Transport {

    void showFare() {
        System.out.println("Transport fare");
    }
}

class Bus extends Transport {

    @Override
    void showFare() {
        System.out.println("Bus fare is Rs. 100");
    }
}

class Rickshaw extends Transport {

    @Override
    void showFare() {
        System.out.println("Rickshaw fare is Rs. 200");
    }
}

class Train extends Transport {

    @Override
    void showFare() {
        System.out.println("Train fare is Rs. 300");
    }
}