"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
from typing import Any, Optional

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the main game components can be instantiated and linked properly.
    
    This test ensures that the basic runtime wiring works as expected,
    verifying that all core components can be created and connected.
    """
    # Test that we can create instances of all core classes
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the game object contains the expected components
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    
    # Verify that the components are of correct types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify that the snake and food are initialized correctly
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_single_step_movement() -> None:
    """
    Test a single step of snake movement to verify core logic.
    
    This test focuses on the fundamental behavior of snake movement
    without UI dependencies.
    """
    # Create a snake at a known position
    initial_position = (5, 5)
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.get_head() == initial_position
    assert len(snake.get_body()) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement occurred
    expected_new_head = (6, 5)  # Moving right by default
    assert snake.get_head() == expected_new_head
    assert len(snake.get_body()) == 1  # Length unchanged after single move
    
    # Change direction and move again
    snake.change_direction((-1, 0))  # Move left
    snake.move()
    
    # Verify second move
    expected_second_head = (5, 5)
    assert snake.get_head() == expected_second_head
    assert len(snake.get_body()) == 1


def test_food_generation() -> None:
    """
    Test food generation logic.
    
    This test ensures food can be generated and positioned correctly.
    """
    # Create food instance
    food = Food(10, 10)
    
    # Verify initial position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Test generating food with snake body to avoid overlap
    snake = Snake((0, 0))
    snake.grow()  # Make snake longer
    
    # Mock the random generation to ensure we get a specific position
    with patch('random.randint') as mock_randint:
        # Simulate a position that would collide with snake
        mock_randint.side_effect = [0, 0, 1, 1]  # First call returns 0,0, second returns 1,1
        
        # Generate new food
        food.generate_food(snake.get_body())
        
        # Verify it's not at snake position
        pos = food.get_position()
        assert pos != (0, 0)  # Should have been re-generated


def test_collision_detection() -> None:
    """
    Test collision detection logic.
    
    This test focuses on the core collision checking functionality.
    """
    # Create game components
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Test food collision
    food_pos = food.get_position()
    # Position snake at food location
    snake = Snake(food_pos)
    
    assert collision.check_food_collision(snake, food) is True
    
    # Test boundary collision - snake head outside grid
    snake = Snake((-1, 5))  # Head outside left boundary
    assert collision.check_boundary_collision(snake) is True
    
    snake = Snake((10, 5))  # Head outside right boundary
    assert collision.check_boundary_collision(snake) is True
    
    snake = Snake((5, -1))  # Head outside top boundary
    assert collision.check_boundary_collision(snake) is True
    
    snake = Snake((5, 10))  # Head outside bottom boundary
    assert collision.check_boundary_collision(snake) is True
    
    # Test self collision - snake collides with itself
    snake = Snake((5, 5))
    snake.grow()  # Now snake has 2 segments
    snake.change_direction((0, 1))  # Move down
    snake.move()  # Move to (5, 6)
    snake.change_direction((1, 0))  # Move right
    snake.move()  # Move to (6, 6)
    snake.change_direction((0, -1))  # Move up
    snake.move()  # Move to (6, 5)
    snake.change_direction((-1, 0))  # Move left
    snake.move()  # Move to (5, 5) - this should cause self collision
    
    assert collision.check_self_collision(snake) is True


def test_game_initialization() -> None:
    """
    Test that the game initializes properly.
    
    This test ensures that all aspects of game initialization work correctly.
    """
    # Test with default parameters
    game = Game()
    
    # Verify all required attributes exist
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_screen')
    assert hasattr(game, '_clock')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    assert hasattr(game, '_cell_size')
    
    # Verify default values
    assert game._grid_width == 20
    assert game._grid_height == 20
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._game_over is False
    assert game._score == 0


if __name__ == "__main__":
    # Run all tests if this file is executed directly
    test_runtime_wiring()
    test_core_rule_single_step_movement()
    test_food_generation()
    test_collision_detection()
    test_game_initialization()
    print("All tests passed!")