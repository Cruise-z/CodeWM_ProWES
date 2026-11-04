"""
Automated test suite for the Python Snake Game.

This module contains tests for the basic runtime wiring and core game rules
to ensure the game functions correctly according to the protocol.
"""

import pygame
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake((5, 5))
    
    # Initial position should be at (5, 5)
    assert snake.get_position() == (5, 5)
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    
    # Should be at (6, 5) after moving right once
    assert snake.get_position() == (6, 5)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    
    # Should be at (6, 6) after moving down once
    assert snake.get_position() == (6, 6)


def test_snake_growth():
    """Test that the snake grows when eating food."""
    snake = Snake((5, 5))
    
    # Initial segments count
    initial_segments = len(snake.get_segments())
    assert initial_segments == 1
    
    # Grow the snake
    snake.grow()
    
    # Should have one more segment
    new_segments = len(snake.get_segments())
    assert new_segments == 2


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(10, 10)
    
    position = food.get_position()
    
    # Position should be within grid bounds
    assert 0 <= position[0] < 10
    assert 0 <= position[1] < 10


def test_collision_detection():
    """Test collision detection between snake and food."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Place food at the same position as snake head
    food._position = (5, 5)
    
    collision = Collision(10, 10)
    
    # Should detect collision
    assert collision.check_collision(snake, food) is True
    
    # Place food elsewhere
    food._position = (0, 0)
    
    # Should not detect collision
    assert collision.check_collision(snake, food) is False


def test_wall_collision():
    """Test wall collision detection."""
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    
    # Should not collide with walls initially
    assert collision.check_wall_collision(snake) is False
    
    # Place snake at wall
    snake._segments = [(10, 5)]  # Right wall
    assert collision.check_wall_collision(snake) is True
    
    # Place snake at top wall
    snake._segments = [(5, -1)]  # Top wall
    assert collision.check_wall_collision(snake) is True


def test_self_collision():
    """Test self collision detection."""
    snake = Snake((5, 5))
    
    # Should not collide with itself initially
    assert snake.check_collision_with_self() is False
    
    # Create a snake that will collide with itself
    snake._segments = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (0, 5), (0, 4)]
    snake._direction = (-1, 0)  # Moving left
    snake.move()  # This should cause self collision
    
    # After moving, snake head should be at (4, 5), which is also a body segment
    assert snake.check_collision_with_self() is True


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    
    # Game should not be over initially
    assert collision.check_game_over(snake) is False
    
    # Test wall collision
    snake._segments = [(10, 5)]  # Hit right wall
    assert collision.check_game_over(snake) is True
    
    # Reset snake
    snake._segments = [(5, 5)]
    
    # Test self collision
    snake._segments = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (0, 5), (0, 4)]
    snake._direction = (-1, 0)
    snake.move()
    assert collision.check_game_over(snake) is True


def test_score_increase():
    """Test that score increases when food is eaten."""
    game = Game()
    
    # Initial score
    assert game._score == 0
    
    # Simulate eating food by manually calling update state
    game._snake._segments = [(5, 5)]  # Snake head at (5, 5)
    game._food._position = (5, 5)  # Food at (5, 5)
    
    # Manually trigger the food-eating logic
    if game._collision.check_collision(game._snake, game._food):
        game._snake.grow()
        game._score += 10
        game._food.regenerate_food(game._snake.get_segments())
    
    # Score should increase by 10
    assert game._score == 10


def test_runtime_wiring():
    """Test basic runtime wiring - ensure modules can be imported and instantiated."""
    # Import all required components
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Verify we can instantiate each class
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they're not None
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None
    
    # Verify the expected attributes exist
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')
    
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    assert hasattr(food, '_position')
    
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_headless_functionality():
    """Test core game functionality without GUI dependencies."""
    # Mock pygame to avoid initialization issues
    with patch('pygame') as mock_pygame:
        # Setup mock behavior for basic pygame operations
        mock_display = MagicMock()
        mock_pygame.display.set_mode.return_value = mock_display
        mock_pygame.time.Clock.return_value = MagicMock()
        
        # Create a game instance
        game = Game()
        
        # Verify initial setup
        assert game._snake is not None
        assert game._food is not None
        assert game._collision is not None
        assert game._score == 0
        assert game._game_over is False
        
        # Test snake movement without rendering
        initial_pos = game._snake.get_position()
        game._snake.change_direction((1, 0))
        game._snake.move()
        
        # Verify snake moved
        new_pos = game._snake.get_position()
        assert new_pos[0] > initial_pos[0]  # Moved right
        
        # Test food regeneration without rendering
        original_food_pos = game._food.get_position()
        game._food.regenerate_food(game._snake.get_segments())
        new_food_pos = game._food.get_position()
        
        # Food should be regenerated at different position
        assert new_food_pos != original_food_pos