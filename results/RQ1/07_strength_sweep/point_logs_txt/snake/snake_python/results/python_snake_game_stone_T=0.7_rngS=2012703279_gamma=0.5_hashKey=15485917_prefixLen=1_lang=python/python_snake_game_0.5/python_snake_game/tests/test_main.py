"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game._screen_width == screen_width
    assert game._screen_height == screen_height
    assert game._segment_size == segment_size
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert not game._game_over
    assert game._score == 0


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    snake.move()
    
    # Assert
    expected_head = (120, 100)  # Moving right by segment_size
    assert snake.head == expected_head
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == 2
    assert snake.segments[-1] == initial_position  # New segment at tail


def test_food_generation():
    """Test that food is generated at valid positions."""
    # Arrange
    segment_size = 20
    food = Food(segment_size)
    boundaries = (800, 600)
    snake_segments = [(100, 100), (80, 100)]
    
    # Act
    food.generate_food(boundaries, snake_segments)
    
    # Assert
    assert not food.is_eaten()
    assert food.position[0] % segment_size == 0
    assert food.position[1] % segment_size == 0
    assert food.position not in snake_segments


def test_collision_detection():
    """Test collision detection logic."""
    # Arrange
    segment_size = 20
    snake = Snake((100, 100), segment_size)
    food = Food(segment_size)
    food._position = (100, 100)  # Place food at snake head
    food._is_eaten = False
    
    collision = Collision()
    boundaries = (800, 600)
    
    # Act & Assert
    # Test food collision
    assert collision.check_food_collision(snake, food) == True
    
    # Test boundary collision (snake at edge)
    snake_b = Snake((0, 100), segment_size)
    assert collision.check_boundary_collision(snake_b, boundaries) == True
    
    # Test self collision
    snake_self = Snake((100, 100), segment_size)
    snake_self.grow()  # Make snake longer
    assert collision.check_self_collision(snake_self) == True


def test_game_run_with_mocked_pygame():
    """Test the game run method with mocked pygame to avoid display issues."""
    # Arrange
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'), \
         patch('pygame.display.get_surface') as mock_display_surface:
        
        # Mock event returns a quit event to exit quickly
        mock_event_get.return_value = [pygame.event.Event(pygame.QUIT)]
        
        # Mock display surface to avoid actual drawing
        mock_surface = mock_display_surface.return_value
        mock_surface.fill = lambda _: None
        mock_surface.blit = lambda *_: None
        
        # Mock clock tick
        mock_clock_instance = mock_clock.return_value
        mock_clock_instance.tick = lambda _: None
        
        game = Game(800, 600, 20)
        
        # Act
        result = game.run_game()
        
        # Assert
        assert result == "game_over"