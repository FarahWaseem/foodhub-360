import { Link } from 'react-router-dom'
import { Facebook, Twitter, Instagram, Mail, Phone, MapPin } from 'lucide-react'

export default function Footer() {
  return (
    <footer className="bg-gray-900 text-gray-300 mt-12">
      <div className="container mx-auto px-4 py-12">
        <div className="grid grid-cols-1 md:grid-cols-4 gap-8">
          {/* About */}
          <div>
            <h3 className="text-white text-lg font-bold mb-4">عن FoodHub 360</h3>
            <p className="text-sm">
              منصة طلب الطعام الأفضل التي تربطك بأفضل المطاعم في مدينتك. اطلب طعامك المفضل بسهولة وسرعة.
            </p>
          </div>

          {/* Quick Links */}
          <div>
            <h3 className="text-white text-lg font-bold mb-4">روابط سريعة</h3>
            <ul className="space-y-2 text-sm">
              <li>
                <Link to="/restaurants" className="hover:text-white transition">
                  المطاعم
                </Link>
              </li>
              <li>
                <Link to="/about" className="hover:text-white transition">
                  من نحن
                </Link>
              </li>
              <li>
                <Link to="/contact" className="hover:text-white transition">
                  اتصل بنا
                </Link>
              </li>
              <li>
                <Link to="/terms" className="hover:text-white transition">
                  الشروط والأحكام
                </Link>
              </li>
            </ul>
          </div>

          {/* Contact */}
          <div>
            <h3 className="text-white text-lg font-bold mb-4">تواصل معنا</h3>
            <ul className="space-y-3 text-sm">
              <li className="flex items-center space-x-2 space-x-reverse">
                <Phone className="h-4 w-4" />
                <span>+970 599 123 456</span>
              </li>
              <li className="flex items-center space-x-2 space-x-reverse">
                <Mail className="h-4 w-4" />
                <span>info@foodhub360.com</span>
              </li>
              <li className="flex items-center space-x-2 space-x-reverse">
                <MapPin className="h-4 w-4" />
                <span>غزة، فلسطين</span>
              </li>
            </ul>
          </div>

          {/* Social Media */}
          <div>
            <h3 className="text-white text-lg font-bold mb-4">تابعنا</h3>
            <div className="flex space-x-4 space-x-reverse">
              <a href="#" className="hover:text-white transition">
                <Facebook className="h-6 w-6" />
              </a>
              <a href="#" className="hover:text-white transition">
                <Twitter className="h-6 w-6" />
              </a>
              <a href="#" className="hover:text-white transition">
                <Instagram className="h-6 w-6" />
              </a>
            </div>
          </div>
        </div>

        <div className="border-t border-gray-800 mt-8 pt-8 text-center text-sm">
          <p>&copy; 2024 FoodHub 360. جميع الحقوق محفوظة.</p>
        </div>
      </div>
    </footer>
  )
}

