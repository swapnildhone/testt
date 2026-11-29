import {test,expect} from '@playwright/test';

test('invoke browser', async(page)=>{
	
})

test('GET users API', async ({ request }) => {
    const response = await request.get(
        'https://reqres.in/api/users?page=2'
    );
    console.log(response.status())
    expect(response.status()).toBe(200);
    console.log(responseBody); 
}); 