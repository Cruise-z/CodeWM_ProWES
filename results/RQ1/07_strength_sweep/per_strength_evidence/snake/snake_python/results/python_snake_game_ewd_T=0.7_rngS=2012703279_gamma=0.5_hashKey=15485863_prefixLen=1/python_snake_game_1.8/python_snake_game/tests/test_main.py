"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(screen_width=800, screen_height=600, segment_size=20, initial_speed=10)
    
    # Verify game configuration
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.initial_speed == 10
    
    # Verify grid dimensions
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Test initial state
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)  # Moving right
    
    # Test movement
    snake.move()
    assert snake.head == (120, 100)  # Moved right by segment_size
    
    # Test direction change
    snake.change_direction((0, -1))  # Up
    snake.move()
    assert snake.head == (120, 80)  # Moved up by segment_size


def test_food_generation():
    """Test food generation within valid bounds."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Generate food multiple times to ensure it stays within bounds
    for _ in range(100):
        old_position = food.position
        food.generate_food()
        
        # Verify position is within valid grid bounds
        assert 0 <= food.position[0] < 800  # grid_width * segment_size
        assert 0 <= food.position[1] < 600  # grid_height * segment_size
        
        # Verify position is aligned to grid
        assert food.position[0] % 20 == 0
        assert food.position[1] % 20 == 0


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Test boundary collision - inside bounds
    assert not collision.check_boundary_collision((100, 100))
    
    # Test boundary collision - outside bounds
    assert collision.check_boundary_collision((-10, 100))
    assert collision.check_boundary_collision((810, 100))
    assert collision.check_boundary_collision((100, -10))
    assert collision.check_boundary_collision((100, 610))
    
    # Test food collision - matching positions
    assert collision.check_food_collision((100, 100), (100, 100))
    
    # Test food collision - different positions
    assert not collision.check_food_collision((100, 100), (120, 100))


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.quit')
def test_game_run(mock_pygame_quit, mock_pygame_event_get, 
                  mock_pygame_clock, mock_pygame_display, mock_pygame_init):
    """Test that the game can be initialized and run without errors."""
    # Mock pygame functions to avoid actual rendering
    mock_pygame_display.return_value = MagicMock()
    mock_pygame_clock.return_value = MagicMock()
    mock_pygame_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    # Create a game instance
    game = Game()
    
    # Mock the pygame clock tick to prevent actual delays
    with patch.object(game, 'clock') as mock_clock:
        mock_clock.tick.return_value = None
        
        # Mock the render method to avoid actual drawing
        with patch.object(game, 'render'):
            # Mock the update_game_state method to avoid actual game logic
            with patch.object(game, 'update_game_state'):
                # Run the game once
                result = game.run_game()
                
                # Verify the result
                assert result == "quit"
                
                # Verify pygame functions were called
                mock_pygame_init.assert_called_once()
                mock_pygame_display.assert_called_once()
                mock_pygame_clock.assert_called_once()
                mock_pygame_quit.assert_called_once()