function vacation (groupSize, typeGroup, day ) {

    let priceWithoutDisc = 0;
    let discountedPrice = 0;
    if (typeGroup == 'Students') {

        if (day == 'Friday') {
            priceWithoutDisc = groupSize * 8.45;
        } else if (day == 'Saturday') {
            priceWithoutDisc = groupSize * 9.80;
        } else if (day == 'Sunday') {
            priceWithoutDisc = groupSize * 10.46;
        }

        if (groupSize >= 30) {
            discountedPrice = priceWithoutDisc * 0.85;
        }

    } else if (typeGroup == 'Business') {

        if (groupSize >= 100) {
            groupSize -= 10;
        }

        if (day == 'Friday') {
            priceWithoutDisc = groupSize * 10.90;
        } else if (day == 'Saturday') {
            priceWithoutDisc = groupSize * 15.60;
        } else if (day == 'Sunday') {
            priceWithoutDisc = groupSize * 16;
        }

    } else if (typeGroup == 'Regular') {

        if (day == 'Friday') {
            priceWithoutDisc = groupSize * 15;
        } else if (day == 'Saturday') {
            priceWithoutDisc = groupSize * 20;
        } else if (day == 'Sunday') {
            priceWithoutDisc = groupSize * 22.50;
        }

        if (groupSize >= 10 && groupSize <= 20) {
            discountedPrice = priceWithoutDisc * 0.95;
        }
    }

    if (discountedPrice == 0) {
        discountedPrice = priceWithoutDisc;
    }

    console.log('Total price: ' + discountedPrice.toFixed(2));

}

vacation(30, 'Students', 'Sunday');
vacation(40, 'Regular', 'Saturday');