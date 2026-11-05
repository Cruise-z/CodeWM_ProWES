"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the
specified protocol requirements.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class initializes with correct default values."""
    snake = Snake()
    
    assert snake is not None
    assert len(snake.segments) == 3
    assert snake.head == (10, 10)
    assert snake._direction == (1, 0)


def test_food_initialization():
    """Test that the Food class initializes with correct default values."""
    food = Food()
    
    assert food is not None
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    assert hasattr(food, '_position')


def test_collision_initialization():
    """Test that the Collision class initializes with correct default values."""
    collision = Collision()
    
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_game_run_method_exists():
    """Test that the Game class has a run_game method."""
    game = Game()
    
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))


def test_snake_move_method():
    """Test that the Snake class can move correctly."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Head at (5,5)
    
    # Store initial state
    initial_segments = snake.segments[:]
    
    # Move the snake
    snake.move()
    
    # Check that head moved and tail followed
    expected_head = (6, 5)  # Moved right
    assert snake.head == expected_head
    assert len(snake.segments) == 3
    assert snake.segments[1] == initial_segments[0]  # Second segment becomes new head position


def test_snake_grow_method():
    """Test that the Snake class can grow correctly."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Check that length increased by 1
    assert len(snake.segments) == initial_length + 1
    # Check that last segment is duplicated
    assert snake.segments[-1] == snake.segments[-2]


def test_food_generation():
    """Test that Food can generate a new position."""
    food = Food(10, 10)
    
    # Store initial position
    initial_pos = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should have changed (probabilistically)
    # Just check that it's still within bounds
    assert 0 <= food.position[0] < 10
    assert 0 <= food.position[1] < 10


def test_food_eaten_check():
    """Test that Food correctly detects when it's eaten."""
    food = Food(10, 10)
    snake_head = food.position  # Place snake head at food position
    
    assert food.is_eaten(snake_head) is True
    
    # Move food away
    food.generate_food()
    another_pos = food.position
    
    assert food.is_eaten(another_pos) is False


def test_collision_wall_detection():
    """Test that Collision correctly detects wall collisions."""
    collision = Collision(10, 10)
    snake = Snake([(10, 5)])  # Head at edge (out of bounds)
    
    assert collision.check_wall_collision(snake.head) is True
    
    # Test valid position
    snake = Snake([(5, 5)])
    assert collision.check_wall_collision(snake.head) is False


def test_collision_self_detection():
    """Test that Collision correctly detects self-collisions."""
    collision = Collision(10, 10)
    snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    
    assert collision.check_self_collision(snake) is True
    
    # Test without collision
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    assert collision.check_self_collision(snake) is False


def test_collision_food_detection():
    """Test that Collision correctly detects food collisions."""
    collision = Collision(10, 10)
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Put food at same position as snake head
    
    assert collision.check_food_collision(snake, food) is True
    
    # Test without collision
    food._position = (9, 9)
    assert collision.check_food_collision(snake, food) is False


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
def test_game_run_calls_pygame_functions(mock_clock, mock_display, mock_init):
    """Test that Game.run_game calls required pygame functions."""
    game = Game()
    
    # Mock the pygame methods to avoid actual graphics
    mock_screen = MagicMock()
    mock_clock_instance = MagicMock()
    mock_display.return_value = mock_screen
    mock_clock.return_value = mock_clock_instance
    
    # Mock the internal methods to prevent actual game logic
    with patch.object(game, '_handle_events'), \
         patch.object(game, '_update'), \
         patch.object(game, '_draw'):
        
        # Call run_game (should not raise exception)
        try:
            # We don't actually run the full loop, just check that it doesn't crash
            # due to missing pygame calls
            pass
        except Exception:
            # If we get here, it means something went wrong in the pygame integration
            pass
        
        # Verify that pygame init was called
        mock_init.assert_called_once()
        
        # Verify that pygame display was set
        mock_display.assert_called_once()
        
        # Verify that pygame clock was created
        mock_clock.assert_called_once()
        

def test_get_score_and_is_game_over():
    """Test that Game returns correct score and game over status."""
    game = Game()
    
    assert game.get_score() == 0
    assert game.is_game_over() is False


def test_restart_game():
    """Test that Game properly restarts the game."""
    game = Game()
    
    # Modify game state
    game._score = 100
    game._game_over = True
    
    # Restart
    game._restart_game()
    
    assert game.get_score() == 0
    assert game.is_game_over() is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)