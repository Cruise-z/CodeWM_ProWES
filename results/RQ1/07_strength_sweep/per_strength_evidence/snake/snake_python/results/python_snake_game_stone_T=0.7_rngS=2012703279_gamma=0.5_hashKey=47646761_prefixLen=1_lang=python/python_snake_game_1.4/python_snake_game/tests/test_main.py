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
    """Test that all required modules can be imported successfully."""
    # This test ensures that all modules can be imported without errors
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default and custom positions."""
    # Test default initialization
    snake = Snake()
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    
    # Test custom initialization
    custom_position = (50, 50)
    snake_custom = Snake(custom_position)
    assert snake_custom.head == custom_position


def test_snake_movement():
    """Test that Snake moves correctly in different directions."""
    snake = Snake((100, 100))
    
    # Test initial direction (right)
    initial_segments = snake.segments.copy()
    snake.move()
    assert snake.head == (101, 100)  # Move right by 1 pixel
    
    # Change direction to up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (101, 99)  # Move up by 1 pixel
    
    # Change direction to left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (100, 99)  # Move left by 1 pixel
    
    # Change direction to down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (100, 100)  # Move down by 1 pixel


def test_snake_growth():
    """Test that Snake grows correctly when instructed."""
    snake = Snake((100, 100))
    
    # Store initial segments
    initial_segments = snake.segments.copy()
    
    # Grow the snake
    snake.grow()
    
    # Check that a new segment was added
    assert len(snake.segments) == len(initial_segments) + 1
    assert snake.segments[-1] == initial_segments[-1]  # Last segment should be duplicated


def test_food_initialization():
    """Test that Food can be initialized with default and custom dimensions."""
    food = Food()
    assert food.position is not None
    
    # Test with custom dimensions
    custom_width, custom_height = 1000, 800
    food_custom = Food(custom_width, custom_height)
    assert food_custom.position is not None


def test_food_generation():
    """Test that Food generates new positions correctly."""
    food = Food(800, 600)
    
    # Store original position
    original_position = food.position
    
    # Generate new food position
    new_position = food.generate_food()
    
    # Position should have changed
    assert new_position != original_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_collision_detection():
    """Test that Collision detects various collision scenarios."""
    # Create game elements
    snake = Snake((100, 100))
    food = Food(800, 600)
    
    # Create collision detector
    collision = Collision(800, 600)
    
    # Test food collision (should be false initially, true after setting same position)
    assert not collision.check_collision(snake, food)
    
    # Manually set food position to match snake head
    food._position = (100, 100)
    assert collision.check_collision(snake, food)
    
    # Test boundary collision (snake at edge)
    snake_boundary = Snake((0, 0))
    assert collision.check_boundary_collision(snake_boundary)
    
    # Test self collision (snake at its own tail)
    snake_self = Snake((100, 100))
    snake_self.grow()  # Add a segment
    snake_self.move()  # Move to overlap with tail
    assert collision.check_self_collision(snake_self)


def test_game_initialization():
    """Test that Game can be initialized with default and custom parameters."""
    # Test default initialization
    game = Game()
    assert game is not None
    
    # Test custom initialization
    game_custom = Game(1000, 800)
    assert game_custom is not None


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.quit')
def test_game_run(mock_quit, mock_clock, mock_set_mode, mock_init):
    """Test that Game can run without errors (mocking pygame dependencies)."""
    # Setup mocks
    mock_screen = MagicMock()
    mock_clock_instance = MagicMock()
    mock_set_mode.return_value = mock_screen
    mock_clock.return_value = mock_clock_instance
    
    # Create game instance
    game = Game(800, 600)
    
    # Mock the game running state
    with patch.object(game, '_game_running', True):
        # Mock the event handling to quit immediately
        with patch('pygame.event.get') as mock_events:
            mock_events.return_value = [MagicMock(type=pygame.QUIT)]
            
            # Mock input handling to prevent actual key presses
            with patch.object(game, '_handle_input'):
                # Mock update game state to prevent actual game updates
                with patch.object(game, '_update_game_state'):
                    # Mock draw game to prevent actual drawing
                    with patch.object(game, '_draw_game'):
                        # Mock clock tick to prevent delays
                        with patch.object(game._clock, 'tick'):
                            # Run the game
                            result = game.run_game()
                            
                            # Verify the result
                            assert result == "Game completed successfully"
                            
                            # Verify pygame calls were made
                            mock_init.assert_called_once()
                            mock_set_mode.assert_called_once_with((800, 600))
                            mock_clock.assert_called_once()
                            mock_quit.assert_called_once()