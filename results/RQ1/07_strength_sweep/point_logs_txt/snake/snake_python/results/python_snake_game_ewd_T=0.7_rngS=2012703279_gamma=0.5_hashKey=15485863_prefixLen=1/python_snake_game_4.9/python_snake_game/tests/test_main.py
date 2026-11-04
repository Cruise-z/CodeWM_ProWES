"""
Protocol test for the Snake Game.

This test file validates the basic runtime wiring and one small core rule
of the snake game implementation, ensuring that the protocol requirements
are met and the core functionality works as expected.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.score == 0
    assert game.running is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test that the Snake class can move properly."""
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # Test initial state
    assert snake.get_head_position() == initial_position
    assert len(snake.get_body_positions()) == 1
    
    # Move the snake
    snake.move()
    
    # After moving, head should be at new position
    expected_new_position = (220, 200)  # Moving right by segment_size (20)
    assert snake.get_head_position() == expected_new_position
    assert len(snake.get_body_positions()) == 1  # Body length should remain the same


def test_snake_growth():
    """Test that the Snake class can grow when eating food."""
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # Grow the snake
    snake.grow()
    
    # Body should now have two segments
    assert len(snake.get_body_positions()) == 2
    assert snake.get_body_positions()[0] == initial_position  # Head position
    assert snake.get_body_positions()[1] == initial_position  # Tail position


def test_food_generation():
    """Test that the Food class can generate food at valid positions."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    food = Food(grid_width, grid_height, segment_size)
    
    # Position should be within grid bounds
    pos = food.get_position()
    assert 0 <= pos[0] < grid_width * segment_size
    assert 0 <= pos[1] < grid_height * segment_size


def test_collision_detection():
    """Test that Collision class can detect food collision."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Create snake at position (200, 200)
    snake = Snake((200, 200), segment_size)
    
    # Create food at same position as snake
    food = Food(grid_width, grid_height, segment_size)
    food.position = (200, 200)
    
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Should detect collision
    assert collision.check_food_collision(snake, food) is True


def test_wall_collision_detection():
    """Test that Collision class can detect wall collision."""
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Create snake at position outside grid bounds
    snake = Snake((-10, 200), segment_size)
    
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Should detect wall collision
    assert collision.check_wall_collision(snake) is True


def test_self_collision_detection():
    """Test that Collision class can detect self collision."""
    segment_size = 20
    
    # Create snake with head overlapping with body
    snake = Snake((200, 200), segment_size)
    snake.body = [(200, 200), (220, 200), (240, 200)]  # Head overlapping with first body segment
    snake.direction = (1, 0)  # Moving right
    
    collision = Collision(40, 30, segment_size)
    
    # Should detect self collision
    assert collision.check_self_collision(snake) is True


def test_game_run_loop():
    """Test that the game can start and end properly."""
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.time.Clock') as mock_clock_class, \
         patch('pygame.display.flip'):
        
        # Mock the clock
        mock_clock = MagicMock()
        mock_clock_class.return_value = mock_clock
        
        # Mock event polling to return quit event immediately
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        game = Game()
        
        # Run the game once
        result = game.run_game()
        
        # Should return game_over when quit
        assert result == "game_over"
        
        # Should have set running to False
        assert game.running is False