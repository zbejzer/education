#include <algorithm>
#include <array>
#include <cmath>
#include <cstring>
#include <iomanip>
#include <iostream>
#include <string>
#include <vector>

using namespace std;

struct HashmapProperties
{
    unsigned int zero_c = 0;
    unsigned int max_v = 0;
    double non_zero_avg = 0;
};

unsigned int getModuloHash(const unsigned int n, const unsigned int modulo);
unsigned int getNumberFromStringMethodA(const string &t);
unsigned int getNumberFromStringMethodB(const string &t);
HashmapProperties analyzeHashmap(const unsigned int *const hashmap, const unsigned int size);

int main()
{
    constexpr array<const unsigned int, 9> m_values = {125, 128, 127, 1020, 1024, 1021, 2050, 2048, 2053};
    const unsigned int m_max = *max_element(m_values.begin(), m_values.end());
    vector<string> keys;
    keys.reserve(2 * m_max);

    for (size_t i = 0; cin.good() && i < 2 * m_max + 1; i++)
    {
        string t;
        cin >> t;
        keys.push_back(t);
    }

    keys.shrink_to_fit();

    for (auto it = m_values.begin(); it != m_values.end(); ++it)
    {
        const unsigned int hashmap_size = *it;
        const unsigned int keys_count = min<unsigned int>(2 * (*it), (unsigned int)keys.size());
        unsigned int *const hashmapA = new unsigned int[hashmap_size];
        unsigned int *const hashmapB = new unsigned int[hashmap_size];
        memset(hashmapA, 0, sizeof(unsigned int) * hashmap_size);
        memset(hashmapB, 0, sizeof(unsigned int) * hashmap_size);

        for (unsigned int i = 0; i < keys_count; ++i)
        {
            unsigned int hash;
            hash = getModuloHash(getNumberFromStringMethodA(keys.at(i)), hashmap_size);
            ++hashmapA[hash];
            hash = getModuloHash(getNumberFromStringMethodB(keys.at(i)), hashmap_size);
            ++hashmapB[hash];
        }

        // for (unsigned int i = 0; i < hashmap_size; i++)
        // {
        //     cout << i << "\t" << hashmap[i] << "\n";
        // }

        HashmapProperties propertiesA = analyzeHashmap(hashmapA, hashmap_size);
        HashmapProperties propertiesB = analyzeHashmap(hashmapB, hashmap_size);

        cout << "\n"
             << setprecision(3)                                                 //
             << right << setw(10) << "m = " << left << setw(10) << hashmap_size //
             << right << setw(10) << "k = " << left << setw(10) << keys_count   //
             << right << setw(10) << "k / m = " << left << keys_count / (double)hashmap_size << "\n";

        cout << right;
        cout << setw(40) << ""     //
             << setw(6) << "HashA" //
             << setw(6) << "HashB" << "\n";
        cout << setw(40) << "Ilosc pozycji zerowych: " //
             << setw(6) << propertiesA.zero_c          //
             << setw(6) << propertiesB.zero_c << "\n";
        cout << setw(40) << "Najwieksza wartosc: " //
             << setw(6) << propertiesA.max_v       //
             << setw(6) << propertiesB.max_v << "\n";
        cout << setw(40) << "Srednia wartosc pozycji niezerowych: " << setprecision(3) //
             << setw(6) << propertiesA.non_zero_avg                                    //
             << setw(6) << propertiesB.non_zero_avg << "\n";

        delete[] hashmapA;
        delete[] hashmapB;
    }

    return EXIT_SUCCESS;
}

unsigned int getModuloHash(const unsigned int n, const unsigned int modulo)
{
    return n % modulo;
}

unsigned int getNumberFromStringMethodA(const string &t)
{
    unsigned int final_val = 0;
    constexpr unsigned int c = 256;

    for (auto it = t.begin(); it != t.end(); ++it)
    {
        unsigned int pair_val = 0;
        pair_val = (unsigned int)*it * c;

        if (it + 1 != t.end())
        {
            ++it;
            pair_val += (unsigned int)*it;
        }

        final_val ^= pair_val;
    }

    return final_val;
}

unsigned int getNumberFromStringMethodB(const string &t)
{
    constexpr unsigned int base = 0b111;
    unsigned int p = 1;
    unsigned int sum = 0;

    for (auto it = t.rbegin(); it != t.rend(); ++it)
    {
        sum += (unsigned int)*it * p;
        p *= base;
    }

    return sum;
}

HashmapProperties analyzeHashmap(const unsigned int *const hashmap, const unsigned int size)
{
    HashmapProperties properties = HashmapProperties();
    unsigned int non_zero_c = 0;
    unsigned int non_zero_sum = 0;

    for (unsigned int i = 0; i < size; i++)
    {
        if (hashmap[i] > properties.max_v)
        {
            properties.max_v = hashmap[i];
        }

        if (hashmap[i] == 0)
        {
            ++properties.zero_c;
        }
        else
        {
            ++non_zero_c;
            non_zero_sum += hashmap[i];
        }
    }

    properties.non_zero_avg = (double)non_zero_sum / non_zero_c;

    return properties;
}
