"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game functionality without relying on the UI.
"""

import sys
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert isinstance(game, Game)
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Horizontal snake
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.segments == [(5, 5), (4, 5), (3, 5)]
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check new position
    assert snake.head == (6, 5)
    assert snake.segments == [(6, 5), (5, 5), (4, 5)]


def test_food_generation():
    """Test food generation logic."""
    food = Food(10, 10)
    
    # Generate food
    food.generate_food()
    
    # Check that food has a valid position
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision(10, 10)
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    
    # Test no collision
    result = collision.check_collision(snake, food)
    assert result == "none"
    
    # Test food collision
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head
    result = collision.check_collision(snake, food)
    assert result == "food"
    
    # Test wall collision
    snake = Snake([(-1, 5)])  # Head out of bounds
    result = collision.check_collision(snake, food)
    assert result == "wall"
    
    # Test self collision
    snake = Snake([(5, 5), (5, 6), (5, 5)])  # Self collision at head
    result = collision.check_collision(snake, food)
    assert result == "self"


def test_game_over_conditions():
    """Test that game properly detects game over conditions."""
    # Test wall collision
    game = Game(10, 10)
    game._snake = Snake([(-1, 5)])  # Snake head out of bounds
    game._update_game_state()
    assert game.game_over is True
    
    # Test self collision
    game = Game(10, 10)
    game._snake = Snake([(5, 5), (5, 6), (5, 5)])  # Self collision
    game._update_game_state()
    assert game.game_over is True


def test_score_tracking():
    """Test that score increases when food is eaten."""
    game = Game(10, 10)
    
    # Initially score should be 0
    assert game.score == 0
    
    # Simulate eating food
    game._snake = Snake([(5, 5)])
    game._food._position = (5, 5)
    game._update_game_state()
    
    # Score should increase
    assert game.score == 1


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.quit')
def test_run_game(mock_pygame_quit, mock_pygame_event_get, 
                  mock_pygame_clock, mock_pygame_display, mock_pygame_init):
    """Test that run_game method executes without errors."""
    # Setup mocks
    mock_pygame_display.return_value = MagicMock()
    mock_pygame_clock.return_value = MagicMock()
    mock_pygame_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    # Create a game instance
    game = Game(10, 10)
    
    # Mock the update_game_state and draw methods to avoid actual rendering
    with patch.object(game, '_update_game_state') as mock_update, \
         patch.object(game, '_draw') as mock_draw:
        
        # Run the game
        result = game.run_game()
        
        # Verify result
        assert result == "success"
        
        # Verify pygame was initialized
        mock_pygame_init.assert_called_once()
        
        # Verify pygame quit was called
        mock_pygame_quit.assert_called_once()