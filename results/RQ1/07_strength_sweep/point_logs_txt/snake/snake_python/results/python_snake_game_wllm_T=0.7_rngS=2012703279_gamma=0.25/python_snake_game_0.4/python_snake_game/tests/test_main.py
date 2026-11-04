"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and work together correctly without requiring a graphical
environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all game components can be imported successfully."""
    # This test ensures the imports work correctly
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake initializes correctly."""
    snake = Snake()
    assert snake.segments == [(100, 100)]
    assert snake.head == (100, 100)
    assert snake._direction == (1, 0)


def test_snake_movement():
    """Test that Snake moves correctly."""
    snake = Snake((0, 0))
    original_segments = snake.segments.copy()
    
    snake.move()
    # After moving, head should have moved one step right
    expected_head = (1, 0)
    assert snake.head == expected_head
    
    # Original segments should not be modified
    assert snake.segments != original_segments


def test_snake_growth():
    """Test that Snake grows correctly."""
    snake = Snake((0, 0))
    initial_length = len(snake.segments)
    
    snake.grow()
    snake.move()
    
    # Should have grown by one segment
    assert len(snake.segments) == initial_length + 1


def test_food_initialization():
    """Test that Food initializes correctly."""
    food = Food()
    assert food.position is not None


def test_food_generation():
    """Test that Food generates food at valid positions."""
    food = Food((10, 10))
    snake_segments = [(5, 5), (5, 6), (5, 7)]
    
    # Generate food and ensure it doesn't overlap with snake
    food.generate_food(snake_segments)
    food_pos = food.position
    
    assert food_pos not in snake_segments
    assert 0 <= food_pos[0] < 10
    assert 0 <= food_pos[1] < 10


def test_collision_initialization():
    """Test that Collision initializes correctly."""
    collision = Collision()
    assert collision._grid_size == (20, 20)


def test_collision_detection():
    """Test that Collision properly detects various collisions."""
    collision = Collision((10, 10))
    
    # Test head collision with body
    head = (5, 5)
    segments = [(5, 5), (5, 6), (5, 7)]
    food_pos = (9, 9)
    
    result = collision.check_collision(head, segments, food_pos)
    assert result["head_collision"] is True
    
    # Test food collision
    head = (9, 9)
    segments = [(5, 5), (5, 6), (5, 7)]
    food_pos = (9, 9)
    
    result = collision.check_collision(head, segments, food_pos)
    assert result["food_collision"] is True
    
    # Test boundary collision
    head = (-1, 5)
    segments = [(5, 5), (5, 6), (5, 7)]
    food_pos = (9, 9)
    
    result = collision.check_collision(head, segments, food_pos)
    assert result["boundary_collision"] is True
    
    # Test no collision
    head = (8, 8)
    segments = [(5, 5), (5, 6), (5, 7)]
    food_pos = (9, 9)
    
    result = collision.check_collision(head, segments, food_pos)
    assert result["head_collision"] is False
    assert result["food_collision"] is False
    assert result["boundary_collision"] is False


def test_game_initialization():
    """Test that Game initializes correctly."""
    game = Game()
    assert game.score == 0
    assert game.game_over is False
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None


@patch('pygame.key.get_pressed')
@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
@patch('pygame.quit')
@patch('pygame.init')
def test_game_run(mock_pygame_init, mock_pygame_quit, mock_clock, 
                  mock_flip, mock_event_get, mock_key_get_pressed):
    """Test that Game can run without errors (headless)."""
    # Setup mocks
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_key_get_pressed.return_value = {}
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Create game instance
    game = Game()
    
    # Mock the drawing functions to avoid actual rendering
    with patch('pygame.draw.rect'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.font.Font'):
        
        # This should not raise an exception
        result = game.run_game()
        
        # Verify it returns expected result
        assert result in ["game_over", "quit"]
        
        # Verify pygame was initialized and quit
        mock_pygame_init.assert_called_once()
        mock_pygame_quit.assert_called_once()


def test_game_reset():
    """Test that Game can be reset correctly."""
    game = Game()
    
    # Modify game state
    game._score = 100
    game._game_over = True
    
    # Reset the game
    game.reset_game()
    
    # Check that state is reset
    assert game.score == 0
    assert game.game_over is False
    assert game._snake.segments == [(100, 100)]
    assert game._snake._direction == (1, 0)
    assert game._snake._growth_pending == 0