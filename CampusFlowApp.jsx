export default function CampusFlowApp() {
  const facilities = [
    {
      id: 1,
      name: 'Computer Lab A',
      type: 'Lab',
      capacity: 60,
      status: 'Available'
    },
    {
      id: 2,
      name: 'Seminar Hall',
      type: 'Hall',
      capacity: 200,
      status: 'Booked'
    },
    {
      id: 3,
      name: 'Classroom C101',
      type: 'Classroom',
      capacity: 80,
      status: 'Available'
    }
  ];

  const bookings = [
    {
      id: 1,
      student: 'Rahul',
      facility: 'Computer Lab A',
      date: '2026-05-29'
    },
    {
      id: 2,
      student: 'Anjali',
      facility: 'Seminar Hall',
      date: '2026-05-30'
    }
  ];

  return (
    <div className="min-h-screen bg-gray-100 p-6">
      <div className="max-w-7xl mx-auto">

        <div className="bg-blue-700 text-white rounded-3xl p-6 shadow-xl mb-6">
          <h1 className="text-4xl font-bold">CampusFlow</h1>
          <p className="text-lg mt-2">
            University Campus Resource Management System
          </p>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-4 gap-6 mb-8">

          <div className="bg-white rounded-2xl shadow-lg p-5">
            <h2 className="text-gray-500 text-sm">Total Facilities</h2>
            <p className="text-3xl font-bold mt-2">50</p>
          </div>

          <div className="bg-white rounded-2xl shadow-lg p-5">
            <h2 className="text-gray-500 text-sm">Active Bookings</h2>
            <p className="text-3xl font-bold mt-2">22</p>
          </div>

          <div className="bg-white rounded-2xl shadow-lg p-5">
            <h2 className="text-gray-500 text-sm">Available Labs</h2>
            <p className="text-3xl font-bold mt-2">12</p>
          </div>

          <div className="bg-white rounded-2xl shadow-lg p-5">
            <h2 className="text-gray-500 text-sm">Usage Rate</h2>
            <p className="text-3xl font-bold mt-2">78%</p>
          </div>
        </div>

        <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">

          <div className="bg-white rounded-3xl shadow-xl p-6">
            <div className="flex justify-between items-center mb-4">
              <h2 className="text-2xl font-bold">Facility Management</h2>
              <button className="bg-blue-600 text-white px-4 py-2 rounded-xl">
                Add Facility
              </button>
            </div>

            <div className="overflow-x-auto">
              <table className="w-full border-collapse">
                <thead>
                  <tr className="bg-gray-200">
                    <th className="p-3 text-left">ID</th>
                    <th className="p-3 text-left">Facility</th>
                    <th className="p-3 text-left">Type</th>
                    <th className="p-3 text-left">Capacity</th>
                    <th className="p-3 text-left">Status</th>
                  </tr>
                </thead>

                <tbody>
                  {facilities.map((facility) => (
                    <tr key={facility.id} className="border-b">
                      <td className="p-3">{facility.id}</td>
                      <td className="p-3">{facility.name}</td>
                      <td className="p-3">{facility.type}</td>
                      <td className="p-3">{facility.capacity}</td>
                      <td className="p-3">
                        <span
                          className={`px-3 py-1 rounded-full text-sm text-white ${
                            facility.status === 'Available'
                              ? 'bg-green-500'
                              : 'bg-red-500'
                          }`}
                        >
                          {facility.status}
                        </span>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </div>

          <div className="bg-white rounded-3xl shadow-xl p-6">
            <h2 className="text-2xl font-bold mb-4">Booking Records</h2>

            <div className="space-y-4">
              {bookings.map((booking) => (
                <div
                  key={booking.id}
                  className="border rounded-2xl p-4 flex justify-between items-center"
                >
                  <div>
                    <h3 className="font-bold text-lg">{booking.student}</h3>
                    <p className="text-gray-600">{booking.facility}</p>
                    <p className="text-sm text-gray-500">{booking.date}</p>
                  </div>

                  <button className="bg-red-500 text-white px-4 py-2 rounded-xl">
                    Cancel
                  </button>
                </div>
              ))}
            </div>
          </div>
        </div>

        <div className="bg-white rounded-3xl shadow-xl p-6 mt-6">
          <h2 className="text-2xl font-bold mb-4">DSA Algorithms Used</h2>

          <div className="grid grid-cols-1 md:grid-cols-3 gap-4">

            <div className="border rounded-2xl p-4">
              <h3 className="font-bold text-lg">AVL Trees</h3>
              <p className="text-gray-600 mt-2">
                Used for efficient classroom booking management.
              </p>
            </div>

            <div className="border rounded-2xl p-4">
              <h3 className="font-bold text-lg">Dijkstra Algorithm</h3>
              <p className="text-gray-600 mt-2">
                Used for shortest campus navigation path.
              </p>
            </div>

            <div className="border rounded-2xl p-4">
              <h3 className="font-bold text-lg">Merge Sort</h3>
              <p className="text-gray-600 mt-2">
                Used to sort booking records efficiently.
              </p>
            </div>
          </div>
        </div>

        <div className="bg-blue-700 text-white rounded-3xl p-5 mt-6 text-center shadow-xl">
          <p className="text-lg">
            CampusFlow © 2026 | Smart University Resource Management System
          </p>
        </div>
      </div>
    </div>
  );
}
