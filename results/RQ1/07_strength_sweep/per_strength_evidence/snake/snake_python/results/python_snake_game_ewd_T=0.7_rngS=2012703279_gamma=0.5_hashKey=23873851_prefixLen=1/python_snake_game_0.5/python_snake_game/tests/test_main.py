"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It focuses on testing the integration between the main components without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Any

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    grid_width = 20
    grid_height = 15
    cell_size = 30
    initial_speed = 100
    
    # Act
    game = Game(grid_width, grid_height, cell_size, initial_speed)
    
    # Assert
    assert game._grid_width == grid_width
    assert game._grid_height == grid_height
    assert game._cell_size == cell_size
    assert game._initial_speed == initial_speed
    assert game._score == 0
    assert game._game_over is False
    assert game._paused is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test that the Snake moves correctly."""
    # Arrange
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    expected_position = (6, 5)  # Moving right by default
    assert snake.get_position() == expected_position
    assert len(snake.get_body()) == 1  # Length should remain the same


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    # Arrange
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.get_body()) == 2  # Should have grown by one segment
    assert snake.get_body()[-1] == (5, 5)  # New segment should be at tail position


def test_food_generation():
    """Test that Food generates at a valid position."""
    # Arrange
    grid_width = 10
    grid_height = 10
    food = Food(grid_width, grid_height)
    
    # Act
    food.generate_food()
    position = food.get_position()
    
    # Assert
    assert 0 <= position[0] < grid_width
    assert 0 <= position[1] < grid_height


def test_collision_detection_no_collision():
    """Test that no collision is detected when none occurs."""
    # Arrange
    grid_width = 10
    grid_height = 10
    collision = Collision(grid_width, grid_height)
    snake = Snake([(5, 5)])
    food = Food(grid_width, grid_height)
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "none"


def test_collision_detection_food_collision():
    """Test that food collision is detected correctly."""
    # Arrange
    grid_width = 10
    grid_height = 10
    collision = Collision(grid_width, grid_height)
    snake = Snake([(5, 5)])
    food = Food(grid_width, grid_height)
    # Place food at snake head position
    food._position = (5, 5)
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "food"


def test_collision_detection_wall_collision():
    """Test that wall collision is detected correctly."""
    # Arrange
    grid_width = 10
    grid_height = 10
    collision = Collision(grid_width, grid_height)
    snake = Snake([(-1, 5)])  # Snake head outside left boundary
    food = Food(grid_width, grid_height)
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "wall"


def test_collision_detection_self_collision():
    """Test that self collision is detected correctly."""
    # Arrange
    grid_width = 10
    grid_height = 10
    collision = Collision(grid_width, grid_height)
    # Create a snake that will collide with itself
    snake = Snake([(5, 5), (6, 5), (7, 5), (7, 6), (7, 7), (6, 7), (5, 7), (5, 6)])
    # Move snake so head hits its own body
    snake._direction = (0, 1)  # Move down
    snake.move()  # This should cause self collision
    
    food = Food(grid_width, grid_height)
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "self"


def test_game_state_update_no_collision():
    """Test game state update when no collision occurs."""
    # Arrange
    game = Game(10, 10, 30, 100)
    original_score = game._score
    original_snake_length = game._snake.get_length()
    
    # Mock the pygame methods to avoid actual rendering
    with patch('pygame.event.get') as mock_event_get, \
         patch('pygame.time.Clock.tick') as mock_clock_tick:
        
        # Mock events to simulate normal gameplay
        mock_event_get.return_value = []
        
        # Act
        game._update_game_state()
        
        # Assert
        assert game._score == original_score  # Score shouldn't change
        assert game._snake.get_length() == original_snake_length  # Snake length shouldn't change
        assert game._game_over is False  # Game shouldn't end


def test_game_state_update_food_collision():
    """Test game state update when food is eaten."""
    # Arrange
    game = Game(10, 10, 30, 100)
    original_score = game._score
    original_snake_length = game._snake.get_length()
    
    # Mock the pygame methods to avoid actual rendering
    with patch('pygame.event.get') as mock_event_get, \
         patch('pygame.time.Clock.tick') as mock_clock_tick, \
         patch.object(game._collision, 'check_collision', return_value='food'):
        
        # Mock events to simulate normal gameplay
        mock_event_get.return_value = []
        
        # Act
        game._update_game_state()
        
        # Assert
        assert game._score == original_score + 10  # Score should increase
        assert game._snake.get_length() == original_snake_length + 1  # Snake should grow
        assert game._game_over is False  # Game shouldn't end


def test_game_state_update_wall_collision():
    """Test game state update when wall collision occurs."""
    # Arrange
    game = Game(10, 10, 30, 100)
    
    # Mock the pygame methods to avoid actual rendering
    with patch('pygame.event.get') as mock_event_get, \
         patch('pygame.time.Clock.tick') as mock_clock_tick, \
         patch.object(game._collision, 'check_collision', return_value='wall'):
        
        # Mock events to simulate normal gameplay
        mock_event_get.return_value = []
        
        # Act
        game._update_game_state()
        
        # Assert
        assert game._game_over is True  # Game should end


def test_game_state_update_self_collision():
    """Test game state update when self collision occurs."""
    # Arrange
    game = Game(10, 10, 30, 100)
    
    # Mock the pygame methods to avoid actual rendering
    with patch('pygame.event.get') as mock_event_get, \
         patch('pygame.time.Clock.tick') as mock_clock_tick, \
         patch.object(game._collision, 'check_collision', return_value='self'):
        
        # Mock events to simulate normal gameplay
        mock_event_get.return_value = []
        
        # Act
        game._update_game_state()
        
        # Assert
        assert game._game_over is True  # Game should end


def test_game_restart():
    """Test that the game can be restarted correctly."""
    # Arrange
    game = Game(10, 10, 30, 100)
    
    # Set up a game over state
    game._game_over = True
    game._score = 50
    
    # Act
    game._restart_game()
    
    # Assert
    assert game._score == 0
    assert game._game_over is False
    assert game._paused is False
    assert game._snake.get_length() == 1  # Snake should reset to initial length
    # The snake should be at the center of the grid
    assert game._snake.get_position() == (5, 5)