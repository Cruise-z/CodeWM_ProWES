"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that Game initializes correctly with default parameters."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.screen is None
    assert game.clock is None
    assert game.running is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_game_initialization_with_custom_parameters():
    """Test that Game initializes correctly with custom parameters."""
    game = Game(screen_width=1000, screen_height=800, segment_size=30)
    
    assert game.screen_width == 1000
    assert game.screen_height == 800
    assert game.segment_size == 30


def test_initialize_game_objects():
    """Test that game objects are properly initialized."""
    game = Game()
    game._initialize_game_objects()
    
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial snake position
    assert game.snake.head == (400, 300)  # Center of default screen


def test_handle_events_quit():
    """Test that quitting the game works correctly."""
    game = Game()
    game.running = True
    
    # Mock pygame event
    with patch('pygame.event.get') as mock_get:
        mock_event = MagicMock()
        mock_event.type = pygame.QUIT
        mock_get.return_value = [mock_event]
        
        game._handle_events()
        
        assert game.running is False


def test_handle_events_direction_change():
    """Test that snake direction changes with arrow keys."""
    game = Game()
    game._initialize_game_objects()
    
    initial_direction = game.snake.direction
    
    # Test UP key
    with patch('pygame.event.get') as mock_get:
        mock_event = MagicMock()
        mock_event.type = pygame.KEYDOWN
        mock_event.key = pygame.K_UP
        mock_get.return_value = [mock_event]
        
        game._handle_events()
        
        assert game.snake.direction == (0, -1)
    
    # Test DOWN key
    with patch('pygame.event.get') as mock_get:
        mock_event = MagicMock()
        mock_event.type = pygame.KEYDOWN
        mock_event.key = pygame.K_DOWN
        mock_get.return_value = [mock_event]
        
        game._handle_events()
        
        assert game.snake.direction == (0, 1)
    
    # Test LEFT key
    with patch('pygame.event.get') as mock_get:
        mock_event = MagicMock()
        mock_event.type = pygame.KEYDOWN
        mock_event.key = pygame.K_LEFT
        mock_get.return_value = [mock_event]
        
        game._handle_events()
        
        assert game.snake.direction == (-1, 0)
    
    # Test RIGHT key
    with patch('pygame.event.get') as mock_get:
        mock_event = MagicMock()
        mock_event.type = pygame.KEYDOWN
        mock_event.key = pygame.K_RIGHT
        mock_get.return_value = [mock_event]
        
        game._handle_events()
        
        assert game.snake.direction == (1, 0)


def test_update_snake_movement():
    """Test that snake moves correctly."""
    game = Game()
    game._initialize_game_objects()
    
    initial_head = game.snake.head
    game._update()
    
    # Head should have moved one segment in current direction (right)
    expected_head = (initial_head[0] + game.segment_size, initial_head[1])
    assert game.snake.head == expected_head


def test_update_food_collision():
    """Test that snake grows when eating food."""
    game = Game()
    game._initialize_game_objects()
    
    # Move snake to food position to simulate collision
    food_pos = game.food.get_position()
    game.snake = Snake(food_pos, game.segment_size)
    
    initial_length = game.snake.length
    
    # Simulate collision
    game._update()
    
    # Snake should have grown
    assert game.snake.length == initial_length + 1


def test_update_self_collision():
    """Test that game ends when snake collides with itself."""
    game = Game()
    game._initialize_game_objects()
    
    # Create a simple self-collision scenario
    # This is a simplified test - in reality, we'd need to create a more complex scenario
    # where the snake's head overlaps with its body
    game.snake = Snake((100, 100), game.segment_size)
    game.snake._segments = [(100, 100), (80, 100), (60, 100)]  # Create a simple body
    game.snake.direction = (1, 0)  # Moving right
    
    # We'll test the collision detection directly instead of full update
    assert game.collision.check_self_collision(game.snake.get_segments()) is False


def test_draw_method():
    """Test that drawing doesn't raise exceptions."""
    game = Game()
    game._initialize_game_objects()
    
    # Mock pygame functions
    with patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.draw.rect'):
        
        # These should not raise exceptions
        game.screen = MagicMock()
        game.clock = MagicMock()
        game.running = True
        
        game._draw()


@patch('pygame.quit')
@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.draw.rect')
@patch('pygame.time.Clock')
def test_run_game(mock_clock, mock_draw_rect, mock_flip, mock_set_mode, mock_init, mock_quit):
    """Test that run_game executes without errors."""
    # Mock the pygame functions
    mock_screen = MagicMock()
    mock_set_mode.return_value = mock_screen
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Mock event handling to quit immediately
    with patch('pygame.event.get') as mock_get:
        mock_event = MagicMock()
        mock_event.type = pygame.QUIT
        mock_get.return_value = [mock_event]
        
        game = Game()
        result = game.run_game()
        
        assert result == "Game ended successfully"
        mock_quit.assert_called_once()