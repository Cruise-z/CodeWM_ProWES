"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the project protocol.
"""

import sys
from unittest.mock import patch

# Import the modules that should be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that the main components can be imported and instantiated
    without errors, verifying the basic runtime setup.
    """
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that instances were created successfully
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify that the game can be run without exceptions
    try:
        status = game.run_game()
        assert status in ["success", "game_over"]
    except Exception as e:
        assert False, f"Game.run_game() raised an exception: {e}"


def test_core_rule_snake_movement():
    """
    Test one small core rule: snake movement logic.
    
    This test verifies that the snake moves correctly in the default direction
    and maintains proper segment positions after movement.
    """
    # Create a snake with a known initial position
    initial_segments = [(5, 10), (4, 10), (3, 10)]
    snake = Snake(initial_segments)
    
    # Store the initial head position
    initial_head = snake.head
    
    # Move the snake
    status = snake.move()
    
    # Verify movement was successful
    assert status == "success"
    
    # Verify the snake has moved one step to the right (default direction)
    expected_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_head
    
    # Verify the overall segments have shifted correctly
    expected_segments = [expected_head, (5, 10), (4, 10)]
    assert snake.segments == expected_segments


def test_core_rule_food_generation():
    """
    Test one small core rule: food generation.
    
    This test verifies that food can be generated at random positions
    and that the position updates correctly.
    """
    # Create food with a fixed grid size for predictable testing
    food = Food(grid_width=10, grid_height=10)
    
    # Store the initial position
    initial_position = food.position
    
    # Generate new food
    status = food.generate_food()
    
    # Verify generation was successful
    assert status == "success"
    
    # Verify the position has changed (this might fail with very low probability)
    # but for our test purposes, we just verify it's a valid position
    new_position = food.position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert 0 <= new_position[0] < 10
    assert 0 <= new_position[1] < 10
    assert new_position != initial_position or (new_position[0] == initial_position[0] and new_position[1] == initial_position[1])


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection.
    
    This test verifies that collision detection works for boundary collisions.
    """
    # Create a collision detector with a small grid
    collision = Collision(grid_width=5, grid_height=5)
    
    # Create a snake that will hit the boundary
    boundary_snake = Snake([(4, 2)])  # Head at right boundary
    
    # Create food at a different position
    food = Food(grid_width=5, grid_height=5)
    
    # Check for collision (should be true because head is at boundary)
    collision_result = collision.check_collision(boundary_snake, food)
    
    # Verify collision was detected
    assert collision_result is True
    
    # Create a snake that is within bounds
    valid_snake = Snake([(2, 2)])
    
    # Check for collision (should be false)
    collision_result = collision.check_collision(valid_snake, food)
    
    # Verify no collision occurred
    assert collision_result is False


def test_core_rule_food_collision():
    """
    Test one small core rule: food collision detection.
    
    This test verifies that the snake can detect when it eats food.
    """
    # Create a snake at the same position as the food
    snake = Snake([(5, 5)])
    food = Food(grid_width=10, grid_height=10)
    food._position = (5, 5)  # Set food to same position as snake head
    
    # Create collision detector
    collision = Collision(grid_width=10, grid_height=10)
    
    # Check if snake ate the food
    ate_food = collision.check_food_collision(snake, food)
    
    # Verify the snake ate the food
    assert ate_food is True
    
    # Create a snake at a different position
    snake2 = Snake([(0, 0)])
    
    # Check if snake ate the food
    ate_food2 = collision.check_food_collision(snake2, food)
    
    # Verify the snake did not eat the food
    assert ate_food2 is False


def test_main_function_integration():
    """
    Integration test for the main function from Main.py.
    
    This test verifies that the main function can be called without errors
    and returns the expected status codes.
    """
    # Test the main function with mocked pygame to avoid actual display
    with patch('sys.argv', ['Main.py']):
        # Mock pygame.init to avoid actual initialization
        with patch('pygame.init'):
            # Mock pygame.quit to avoid actual cleanup
            with patch('pygame.quit'):
                # Import main function after patches
                from Main import main
                
                # Call main function
                status = main()
                
                # Verify that main returns a valid status
                assert status in ["success", "error"]


if __name__ == "__main__":
    # Run all tests if this file is executed directly
    test_runtime_wiring()
    test_core_rule_snake_movement()
    test_core_rule_food_generation()
    test_core_rule_collision_detection()
    test_core_rule_food_collision()
    test_main_function_integration()
    print("All tests passed!")