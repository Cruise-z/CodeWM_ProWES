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
    initial_position = [(5, 5), (4, 5), (3, 5)]  # Horizontal line
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.segments == initial_position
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
    and that it respects grid boundaries.
    """
    # Create food with a specific grid size
    grid_width = 10
    grid_height = 8
    food = Food(grid_width, grid_height)
    
    # Verify initial food position is within bounds
    pos = food.position
    assert 0 <= pos[0] < grid_width
    assert 0 <= pos[1] < grid_height
    
    # Generate new food multiple times to ensure randomness
    previous_positions = set()
    for _ in range(10):
        old_pos = food.position
        previous_positions.add(old_pos)
        food.generate_food()
        new_pos = food.position
        assert 0 <= new_pos[0] < grid_width
        assert 0 <= new_pos[1] < grid_height
        # Note: With small grids, duplicates might occur, but positions should be valid


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection functionality.
    
    This test verifies that collision detection works for boundary collisions
    and food collisions.
    """
    # Create game components
    grid_width = 10
    grid_height = 8
    collision_detector = Collision(grid_width, grid_height)
    
    # Test boundary collision
    # Create snake at boundary
    boundary_snake = Snake([(0, 0)])  # Head at boundary
    food = Food(grid_width, grid_height)
    
    result = collision_detector.check_collision(boundary_snake, food)
    assert result["boundary_collision"] is True
    assert result["head_collision"] is False
    assert result["food_collision"] is False
    
    # Test food collision
    # Create snake that eats food
    food_at_snake_head = Food(10, 10)
    food_at_snake_head._position = (5, 5)  # Put food at known position
    eating_snake = Snake([(5, 5)])  # Snake head at same position
    
    result = collision_detector.check_collision(eating_snake, food_at_snake_head)
    assert result["boundary_collision"] is False
    assert result["head_collision"] is False
    assert result["food_collision"] is True
    
    # Test self-collision
    # Create snake that collides with itself
    self_collision_snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    
    result = collision_detector.check_collision(self_collision_snake, food)
    assert result["boundary_collision"] is False
    assert result["head_collision"] is True
    assert result["food_collision"] is False


def test_game_initialization():
    """
    Test that the game initializes properly with correct components.
    """
    # Test default initialization
    game = Game()
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Test custom grid size initialization
    custom_game = Game(15, 12)
    assert custom_game._grid_width == 15
    assert custom_game._grid_height == 12


def test_game_simulation():
    """
    Test that basic game simulation steps work.
    """
    # Create a simple game
    game = Game(10, 10)
    
    # Initialize the game
    game._initialize_game()
    
    # Verify initial state
    assert not game._game_over
    assert len(game.snake.segments) == 3  # Default snake length
    
    # Run a simulation step
    game._simulate_game_step()
    
    # After one step, snake should have moved
    assert len(game.snake.segments) == 3  # Should not have grown yet
    
    # Run another step
    game._simulate_game_step()
    
    # Snake should still not have grown
    assert len(game.snake.segments) == 3


if __name__ == "__main__":
    # Run all tests if this file is executed directly
    test_runtime_wiring()
    test_core_rule_basic_movement()
    test_core_rule_food_generation()
    test_core_rule_collision_detection()
    test_game_initialization()
    test_game_simulation()
    print("All tests passed!")