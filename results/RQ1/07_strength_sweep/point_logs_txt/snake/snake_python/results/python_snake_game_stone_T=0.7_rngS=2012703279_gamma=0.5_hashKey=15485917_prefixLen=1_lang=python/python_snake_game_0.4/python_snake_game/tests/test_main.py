"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and work together correctly without requiring a graphical environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all core modules can be imported successfully."""
    # This test ensures the imports work as expected
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default parameters."""
    snake = Snake(initial_position=(100, 100))
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)  # Default direction is right
    assert len(snake.segments) == 1


def test_snake_movement():
    """Test that Snake moves correctly."""
    snake = Snake(initial_position=(100, 100))
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved right by segment size (20)
    expected_head = (120, 100)
    assert snake.head == expected_head


def test_snake_growth():
    """Test that Snake grows correctly when instructed."""
    snake = Snake(initial_position=(100, 100))
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Length should have increased by 1
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that Food can be generated at valid positions."""
    food = Food(segment_size=20)
    
    # Mock snake segments to avoid actual collision checks
    snake_segments = [(0, 0), (20, 0), (40, 0)]
    
    # Generate food
    food.generate_food(800, 600, snake_segments)
    
    # Food should be positioned somewhere valid
    assert food.is_eaten() is False
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Create a snake and food for testing
    snake = Snake(initial_position=(100, 100))
    food = Food(segment_size=20)
    food.position = (100, 100)  # Place food at snake's head
    
    # Test snake-food collision
    assert collision.check_snake_food_collision(snake, food) is True
    
    # Test boundary collision (snake head out of bounds)
    snake_out_of_bounds = Snake(initial_position=(-10, 100))
    assert collision.check_snake_boundary_collision(snake_out_of_bounds, 800, 600) is True
    
    # Test self collision (snake head collides with body)
    snake_self_collision = Snake(initial_position=(100, 100))
    snake_self_collision.grow()  # Make snake longer
    snake_self_collision.move()  # Move so head touches body
    assert collision.check_snake_self_collision(snake_self_collision) is True


def test_game_initialization():
    """Test that Game can be initialized correctly."""
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


@patch('pygame.key.get_pressed')
@patch('pygame.event.get')
def test_game_update_no_collision(mock_event_get, mock_key_get_pressed):
    """Test game update logic when no collisions occur."""
    # Setup mocks
    mock_event_get.return_value = []
    mock_key_get_pressed.return_value = {pygame.K_RIGHT: True}
    
    # Create game instance
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    # Initial state
    initial_score = game.score
    initial_snake_length = len(game.snake.segments)
    
    # Call update
    game.update()
    
    # Score should not change
    assert game.score == initial_score
    
    # Snake should have moved (length unchanged)
    assert len(game.snake.segments) == initial_snake_length


def test_game_over_conditions():
    """Test that game properly detects game over conditions."""
    # Test boundary collision
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    game.snake = Snake(initial_position=(-10, 100))  # Out of bounds
    
    game.update()
    assert game.game_over is True
    
    # Reset game
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    game.snake = Snake(initial_position=(100, 100))
    game.snake.grow()
    game.snake.move()  # Move so head touches body
    
    game.update()
    assert game.game_over is True