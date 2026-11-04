"""
Test suite for the Python Snake Game protocol compliance.

This module contains tests that verify the basic runtime wiring
and one small core rule of the snake game implementation.
"""

import sys
from unittest.mock import patch

# Import the modules that are part of the core domain logic
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that the main modules can be imported and instantiated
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
    
    # Verify that properties work as expected
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')


def test_core_rule_basic_movement():
    """
    Test one small core rule: snake movement functionality.
    
    This test verifies that the snake can move in different directions
    and that its segments update correctly.
    """
    # Create a snake with a known initial position
    initial_segments = [(5, 5), (4, 5), (3, 5)]  # Horizontal line
    snake = Snake(initial_segments)
    
    # Verify initial state
    assert snake.segments == initial_segments
    assert snake.head == (5, 5)
    
    # Move snake right (default direction)
    snake.move()
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 5)
    
    # Change direction up
    snake.change_direction((0, -1))
    snake.move()
    expected_segments = [(6, 4), (6, 5), (5, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 4)
    
    # Change direction left
    snake.change_direction((-1, 0))
    snake.move()
    expected_segments = [(5, 4), (6, 4), (6, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (5, 4)


def test_core_rule_food_generation():
    """
    Test one small core rule: food generation functionality.
    
    This test verifies that food can be generated at random positions
    and that the position updates correctly.
    """
    # Create food with standard grid size
    food = Food()
    
    # Generate food multiple times and ensure positions are valid
    for _ in range(10):
        old_position = food.position
        food.generate_food()
        new_position = food.position
        
        # Position should have changed
        assert old_position != new_position
        
        # Position should be within bounds (0 to grid_width-1, 0 to grid_height-1)
        assert 0 <= new_position[0] < food._grid_width
        assert 0 <= new_position[1] < food._grid_height


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection functionality.
    
    This test verifies that collision detection works correctly for:
    - Boundary collisions
    - Self-collision
    - Food collision
    """
    # Create a simple game scenario
    game = Game(10, 10)  # 10x10 grid
    
    # Test boundary collision
    # Place snake at edge of grid
    game._snake = Snake([(9, 5)])  # Snake head at right edge
    game._food = Food(10, 10)
    game._food._position = (0, 0)  # Food at different position
    
    collision_result = game._collision.check_collision(game._snake, game._food)
    
    # Should detect boundary collision since head is at x=9 and grid width is 10
    assert collision_result["boundary_collision"] is True
    assert collision_result["head_collision"] is False
    assert collision_result["food_collision"] is False
    
    # Test self collision
    # Create snake that will collide with itself
    game._snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (0, 5)])
    game._snake.change_direction((1, 0))  # Move right
    game._snake.move()  # Move to create self-collision
    # Head will be at (6, 5) and body at (5, 5), so no self collision yet
    # Let's make it collide by moving head back to a body segment
    game._snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (0, 5)])
    game._snake.change_direction((-1, 0))  # Move left
    game._snake.move()  # Move head to (4,5) which is a body segment
    collision_result = game._collision.check_collision(game._snake, game._food)
    
    # Should detect head collision since head is at (4,5) which is also a body segment
    assert collision_result["head_collision"] is True
    assert collision_result["boundary_collision"] is False
    assert collision_result["food_collision"] is False
    
    # Test food collision
    game._snake = Snake([(5, 5)])
    game._food._position = (5, 5)  # Food at same position as snake head
    collision_result = game._collision.check_collision(game._snake, game._food)
    
    # Should detect food collision
    assert collision_result["food_collision"] is True
    assert collision_result["head_collision"] is False
    assert collision_result["boundary_collision"] is False


def test_game_initialization():
    """
    Test that the game initializes properly with correct components.
    """
    game = Game(15, 10)
    
    # Verify grid dimensions are set correctly
    assert game._grid_width == 15
    assert game._grid_height == 10
    
    # Verify components are initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify game state is initialized correctly
    assert game._game_over is False


def test_game_simulation_step():
    """
    Test the simulation step of the game to ensure proper interactions.
    """
    # Create a game with small grid for easier testing
    game = Game(5, 5)
    
    # Initialize game state
    game._initialize_game()
    
    # Verify initial state
    assert game._snake.segments == [(5, 5), (4, 5), (3, 5)]
    assert game._game_over is False
    
    # Simulate a step - this should move the snake and potentially trigger collisions
    game._simulate_game_step()
    
    # Snake should have moved
    assert game._snake.segments != [(5, 5), (4, 5), (3, 5)]
    
    # Game should not be over unless collision occurs
    assert game._game_over is False


if __name__ == "__main__":
    # Run the tests
    test_runtime_wiring()
    test_core_rule_basic_movement()
    test_core_rule_food_generation()
    test_core_rule_collision_detection()
    test_game_initialization()
    test_game_simulation_step()
    print("All tests passed!")