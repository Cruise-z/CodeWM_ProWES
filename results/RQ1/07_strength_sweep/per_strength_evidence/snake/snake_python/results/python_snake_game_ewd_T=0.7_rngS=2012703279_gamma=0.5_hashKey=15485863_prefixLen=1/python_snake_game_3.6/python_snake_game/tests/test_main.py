"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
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
    game = Game(20, 15)
    
    assert game._board_width == 20
    assert game._board_height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement():
    """Test that the Snake class can move in all directions."""
    snake = Snake((10, 10), "RIGHT")
    
    # Test moving right
    snake.move()
    assert snake.head == (11, 10)
    
    # Test changing direction and moving
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (11, 9)
    
    # Test moving left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (10, 9)
    
    # Test moving down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (10, 10)


def test_food_generation():
    """Test that Food class can generate food at valid positions."""
    food = Food(20, 15)
    
    # Generate new food
    food.generate_food()
    
    # Check that food position is within board boundaries
    x, y = food.position
    assert 0 <= x < 20
    assert 0 <= y < 15


def test_collision_detection():
    """Test that Collision class can detect various collision types."""
    # Create game components
    snake = Snake((5, 5))
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Test no collision
    result = collision.check_collision(snake, food)
    assert result == "NONE"
    
    # Test food collision
    snake = Snake((5, 5))
    food._position = (5, 5)  # Place food where snake is
    result = collision.check_collision(snake, food)
    assert result == "FOOD"
    
    # Test wall collision (snake head at boundary)
    snake = Snake((0, 5))  # Snake head at left boundary
    result = collision.check_collision(snake, food)
    assert result == "WALL"
    
    # Test self collision
    snake = Snake((5, 5))
    snake.grow()  # Grow to create a longer snake
    snake.move()  # Move to cause head to overlap with body
    result = collision.check_collision(snake, food)
    assert result == "SELF"


def test_game_over_conditions():
    """Test that game properly detects game over conditions."""
    game = Game(10, 10)
    
    # Test wall collision
    game._snake = Snake((0, 5))  # Snake head at boundary
    game._update_state()
    assert game._game_over is True
    
    # Reset game and test self collision
    game = Game(10, 10)
    game._snake = Snake((5, 5))
    game._snake.grow()
    game._snake.move()
    game._update_state()
    assert game._game_over is True


def test_score_updates():
    """Test that score updates correctly when food is eaten."""
    game = Game(10, 10)
    
    # Simulate eating food
    game._snake = Snake((5, 5))
    game._food._position = (5, 5)  # Position food where snake is
    game._update_state()
    
    assert game._score == 10
    assert game._snake._growing is True


@patch('pygame.display.set_mode')
@patch('pygame.display.get_surface')
@patch('pygame.event.get')
@patch('pygame.time.Clock')
def test_game_run(mock_clock, mock_event_get, mock_get_surface, mock_set_mode):
    """Test that the game run method executes without errors."""
    # Setup mocks
    mock_surface = MagicMock()
    mock_get_surface.return_value = mock_surface
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT),
    ]
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Create game and run for one iteration
    game = Game(10, 10)
    game._snake = Snake((5, 5))
    
    # Mock the rendering methods to avoid actual pygame calls
    with patch.object(game, '_render') as mock_render:
        with patch.object(game, '_update_state') as mock_update:
            try:
                game.run_game()
                # If we reach here, the game loop ran without exception
                assert True
            except Exception:
                pytest.fail("Game run method raised an exception")


if __name__ == "__main__":
    pytest.main([__file__])