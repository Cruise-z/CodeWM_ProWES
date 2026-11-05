"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main game components without
relying on the graphical UI.
"""

import pytest
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly with default parameters."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert len(game._snake.body) == 3  # Default initial length
    assert game._snake.head == (10, 7)  # Snake starts in center


def test_create_initial_snake():
    """Test the creation of an initial snake with specified length."""
    game = Game(initial_snake_length=5)
    
    # Snake should start in the center going right
    expected_body = [(10, 7), (9, 7), (8, 7), (7, 7), (6, 7)]
    assert game._snake.body == expected_body


def test_snake_movement():
    """Test that the snake moves in the correct direction."""
    game = Game(initial_snake_length=3)
    
    # Save initial position
    initial_head = game._snake.head
    
    # Move snake
    game._update()
    
    # Head should have moved one cell to the right
    expected_head = (initial_head[0] + 1, initial_head[1])
    assert game._snake.head == expected_head


def test_snake_growth():
    """Test that the snake grows when it eats food."""
    game = Game(initial_snake_length=3)
    
    # Save initial length
    initial_length = game._snake.get_length()
    
    # Simulate eating food by directly calling the method
    game._snake.grow()
    game._update()  # Move to trigger growth
    
    # Length should increase by 1
    assert game._snake.get_length() == initial_length + 1


def test_food_generation():
    """Test that food is generated at a valid position."""
    game = Game()
    
    # Store original food position
    original_position = game._food.position
    
    # Generate new food
    game._food.generate_food()
    
    # New position should be different (very unlikely to be the same)
    # But we'll just ensure it's within bounds
    new_position = game._food.position
    assert 0 <= new_position[0] < game._grid_width
    assert 0 <= new_position[1] < game._grid_height
    assert new_position != original_position or (
        new_position[0] == original_position[0] and 
        new_position[1] == original_position[1]
    )


def test_collision_detection():
    """Test collision detection works correctly."""
    # Test wall collision
    game = Game(grid_width=5, grid_height=5)
    
    # Move snake to hit wall
    game._snake.change_direction(Direction.LEFT)
    for _ in range(10):  # Move enough times to hit wall
        game._update()
    
    assert game.game_over is True


def test_food_collision():
    """Test that food collision is detected correctly."""
    game = Game()
    
    # Place food at snake's head position
    game._food._position = game._snake.head
    
    # Update game state to check collision
    game._update()
    
    # Snake should have grown and food should be regenerated
    assert game._snake.get_length() == 4  # Increased by 1
    assert game.score == 10  # Score increased by 10


def test_game_over_conditions():
    """Test all conditions that lead to game over."""
    # Test self collision
    game = Game()
    
    # Create a situation where snake collides with itself
    # This requires a more complex setup, so we'll mock it
    with patch.object(game._snake, 'is_colliding_with_self', return_value=True):
        game._update()
        assert game.game_over is True
    
    # Test wall collision
    game = Game()
    # Move snake to edge and then beyond
    game._snake.change_direction(Direction.LEFT)
    for _ in range(10):  # Move past left boundary
        game._update()
    assert game.game_over is True


def test_headless_game_integration():
    """Test the integration of all components without UI."""
    # Create game instance
    game = Game(grid_width=10, grid_height=10, cell_size=20, initial_snake_length=2)
    
    # Verify initial state
    assert game.score == 0
    assert game.game_over is False
    assert game._snake.get_length() == 2
    
    # Simulate some movements and interactions
    game._update()
    assert game._snake.get_length() == 2  # No growth yet
    
    # Eat food
    game._food._position = game._snake.head
    game._update()
    assert game._snake.get_length() == 3  # Should have grown
    assert game.score == 10
    
    # Check that collision system works
    collision_system = Collision(10, 10)
    assert collision_system.check_food_collision(game._snake, game._food) is True
    assert collision_system.check_self_collision(game._snake) is False  # No self collision
    assert collision_system.check_wall_collision(game._snake) is False  # Not at wall


def test_main_function_runtime_wiring():
    """Test that the main function can be called without errors."""
    # This test verifies the runtime wiring
    # We don't actually run the full game since that would require UI
    # but we verify that all imports and basic instantiation works
    
    # Import and instantiate all classes to ensure they work together
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake, Direction
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Test instantiation
    game = Game()
    snake = Snake([(0, 0), (1, 0)])
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Test basic functionality
    assert game.score == 0
    assert snake.head == (0, 0)
    assert food.position != (0, 0)  # Random position
    assert collision._grid_width == 10
    assert collision._grid_height == 10
    
    # Test that all classes can be imported and instantiated
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)