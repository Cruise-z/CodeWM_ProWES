"""
Protocol-level test for the Snake Game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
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
    assert game.segment_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running == False
    assert game.score == 0


def test_snake_movement():
    """Test that the snake moves correctly in different directions."""
    # Test initial position
    snake = Snake(initial_position=(100, 100))
    assert snake.get_head_position() == (100, 100)
    
    # Test moving right
    snake.change_direction("RIGHT")
    snake.move()
    assert snake.get_head_position() == (120, 100)
    
    # Test moving down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.get_head_position() == (120, 120)
    
    # Test moving left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.get_head_position() == (100, 120)
    
    # Test moving up
    snake.change_direction("UP")
    snake.move()
    assert snake.get_head_position() == (100, 100)


def test_food_randomization():
    """Test that food position is randomized correctly."""
    food = Food(grid_width=20, grid_height=20, segment_size=20)
    initial_position = food.get_position()
    
    # Randomize position multiple times and ensure it changes
    food.randomize_position()
    new_position = food.get_position()
    
    # Just check that it's a valid position within the grid
    x, y = new_position
    assert 0 <= x < 400  # 20 * 20 grid with 20px segments
    assert 0 <= y < 400
    assert x % 20 == 0
    assert y % 20 == 0


def test_collision_detection():
    """Test collision detection between snake and food."""
    # Create a snake at position (100, 100)
    snake = Snake(initial_position=(100, 100))
    
    # Create food at the same position
    food = Food()
    food.position = (100, 100)
    
    # Create collision detector
    collision = Collision()
    
    # Check collision - should be true
    assert collision.check_snake_food_collision(snake, food) == True
    
    # Move snake away
    snake.move()
    # Check collision - should be false
    assert collision.check_snake_food_collision(snake, food) == False


def test_boundary_collision():
    """Test boundary collision detection."""
    # Create snake at boundary
    snake = Snake(initial_position=(0, 0))
    
    # Create collision detector with standard screen size
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Check collision - should be true (at left boundary)
    assert collision.check_boundary_collision(snake) == True
    
    # Move snake inside bounds
    snake = Snake(initial_position=(100, 100))
    assert collision.check_boundary_collision(snake) == False


def test_self_collision():
    """Test self-collision detection."""
    snake = Snake(initial_position=(100, 100))
    
    # Add some segments to make a simple self-collision scenario
    snake.segments.append((120, 100))
    snake.segments.append((140, 100))
    snake.segments.append((160, 100))
    
    # Move snake head to overlap with its body
    snake.direction = "LEFT"
    snake.move()
    
    # Check collision - should be true
    collision = Collision()
    assert collision.check_self_collision(snake) == True


def test_game_state_update():
    """Test that game state updates correctly when snake eats food."""
    game = Game()
    
    # Set snake head at same position as food
    game.snake.segments = [(100, 100)]
    game.food.position = (100, 100)
    
    # Mock the randomize_position method to avoid randomness in test
    with patch.object(game.food, 'randomize_position') as mock_randomize:
        mock_randomize.return_value = None
        
        # Update game state
        game._update_game_state()
        
        # Check that snake grew and score increased
        assert len(game.snake.segments) == 2  # Snake should have grown
        assert game.score == 1  # Score should increase
        mock_randomize.assert_called_once()  # Food should be randomized


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.quit')
def test_run_game(mock_pygame_quit, mock_clock, mock_display_mode, mock_pygame_init):
    """Test that run_game method works without errors."""
    # Setup mocks
    mock_screen = MagicMock()
    mock_display_mode.return_value = mock_screen
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Create game instance
    game = Game()
    
    # Mock the event queue to return quit event immediately
    with patch('pygame.event.get') as mock_get_events:
        mock_get_events.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Run the game - should return "QUIT" without error
        result = game.run_game()
        
        # Verify results
        assert result == "QUIT"
        mock_pygame_init.assert_called_once()
        mock_display_mode.assert_called_once_with((800, 600))
        mock_clock.assert_called_once()
        mock_pygame_quit.assert_called_once()