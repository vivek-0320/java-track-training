interface PassengerProfile {
    name: string
    address?: {
        city?: string
        pincode?: number
    }
}
const passenger: PassengerProfile = {
    name: 'Amit',
    address: {
        city: 'Pune'
    }
}
console.log(passenger.address?.city);
console.log(passenger.address?.pincode);