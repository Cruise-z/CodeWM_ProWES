"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Given
    screen_size = (800, 600)
    
    # When
    game = Game(screen_size)
    
    # Then
    assert game._screen_size == screen_size
    assert game._segment_size == 20
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """Test that the Snake can move correctly."""
    # Given
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # When
    snake.move()
    
    # Then
    segments = snake.get_segments()
    assert segments[0] == (120, 100)  # Head should have moved right


def test_food_generation():
    """Test that Food can be generated at random positions."""
    # Given
    grid_size = (800, 600)
    food = Food(grid_size, 20)
    
    # When
    original_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Then
    # Position should have changed
    assert original_position != new_position


def test_collision_detection_with_food():
    """Test that collision detection works for food."""
    # Given
    snake_head = (100, 100)
    food_position = (100, 100)
    
    # When
    result = Collision.check_collision_with_food(snake_head, food_position)
    
    # Then
    assert result is True


def test_collision_detection_with_walls():
    """Test that collision detection works for walls."""
    # Given
    snake_head = (-10, 100)
    screen_size = (800, 600)
    segment_size = 20
    
    # When
    result = Collision.check_collision_with_walls(snake_head, screen_size, segment_size)
    
    # Then
    assert result is True


def test_collision_detection_with_self():
    """Test that collision detection works for self."""
    # Given
    segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with itself
    
    # When
    result = Collision.check_collision_with_self(segments)
    
    # Then
    assert result is True


def test_game_over_when_hitting_walls():
    """Test that game ends when snake hits wall."""
    # Given
    game = Game((800, 600))
    # Force snake to hit wall
    game._snake = Snake((0, 300), 20)
    game._snake.change_direction((-1, 0))  # Move left
    
    # When
    game._update_game_state()
    
    # Then
    assert game._game_over is True


def test_game_over_when_hitting_self():
    """Test that game ends when snake hits itself."""
    # Given
    game = Game((800, 600))
    # Create a snake that will collide with itself
    game._snake = Snake((400, 300), 20)
    game._snake.change_direction((1, 0))
    game._snake.move()  # Move right
    game._snake.change_direction((0, 1))
    game._snake.move()  # Move down
    game._snake.change_direction((-1, 0))
    game._snake.move()  # Move left - this will cause collision
    
    # When
    game._update_game_state()
    
    # Then
    assert game._game_over is True


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.quit')
def test_main_game_flow(mock_pygame_quit, mock_flip, mock_set_mode, mock_pygame_init):
    """Test the main game flow through a mocked pygame environment."""
    # Given
    mock_screen = MagicMock()
    mock_set_mode.return_value = mock_screen
    mock_pygame_init.return_value = None
    
    # When
    game = Game((800, 600))
    
    # Then
    # Verify initialization
    assert game._screen_size == (800, 600)
    assert game._segment_size == 20
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert game._game_over is False
    assert game._score == 0