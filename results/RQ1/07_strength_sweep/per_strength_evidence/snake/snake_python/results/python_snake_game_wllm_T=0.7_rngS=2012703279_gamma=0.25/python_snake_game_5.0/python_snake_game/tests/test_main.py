"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game components are properly initialized
    assert game is not None
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial game state
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at initial position
    snake = Snake(initial_position=(100, 100), initial_direction="RIGHT")
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that the head moved correctly
    expected_head = (110, 100)  # Move right by 10 units
    assert snake.head == expected_head
    
    # Check that the segment list was updated
    assert len(snake.segments) == 1
    assert snake.segments[0] == expected_head


def test_food_generation():
    """Test that food generates at valid positions."""
    # Create food with default parameters
    food = Food()
    
    # Check that food has a valid position
    position = food.position
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert isinstance(position[0], int)
    assert isinstance(position[1], int)
    
    # Generate new food and verify it's different
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Positions should be different (though not guaranteed, very likely)
    # Just verify it generates valid positions
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert isinstance(new_position[0], int)
    assert isinstance(new_position[1], int)


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector
    collision = Collision()
    
    # Create a snake and food for testing
    snake = Snake(initial_position=(100, 100), initial_direction="RIGHT")
    food = Food()
    
    # Set food position to match snake head
    food._position = (100, 100)
    
    # Check food collision (should be true)
    assert collision.check_food_collision(snake, food) is True
    
    # Set food to different position
    food._position = (200, 200)
    
    # Check food collision (should be false)
    assert collision.check_food_collision(snake, food) is False


def test_runtime_wiring():
    """Test basic runtime wiring of all components."""
    # This test ensures that all modules can be imported and linked correctly
    # Import all modules to verify they don't cause import errors
    
    # These imports should not raise ImportError
    from python_snake_game import Game, Snake, Food, Collision
    
    # Create instances to verify they work together
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Basic sanity checks
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify that the game can be run without errors (just test instantiation)
    # This covers the runtime entry point functionality
    assert hasattr(game, '_handle_events')
    assert hasattr(game, '_update_game_state')
    assert hasattr(game, '_draw_game_elements')
    assert hasattr(game, 'run_game')
    
    # Verify that the game components are connected properly
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None