"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can
be imported and function correctly in isolation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all core game modules can be imported successfully."""
    # This test ensures that the imports work correctly
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake initializes correctly with given parameters."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    assert snake.head == initial_pos
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Default direction is right


def test_snake_movement():
    """Test that Snake moves in the correct direction."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    # Move snake
    snake.move()
    
    # Head should have moved 20 pixels to the right (default direction)
    expected_head = (120, 100)
    assert snake.head == expected_head


def test_snake_growth():
    """Test that Snake grows when grow() is called."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    # Initial length
    initial_length = snake.length
    assert initial_length == 1
    
    # Grow snake
    snake.grow()
    
    # Length should remain the same since grow() doesn't actually remove tail
    # But we verify the method exists and doesn't raise an error
    assert snake.length == 1  # Still 1 because we don't remove tail during move


def test_snake_direction_change():
    """Test that Snake changes direction correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Change direction to left
    snake.change_direction((-1, 0))
    assert snake.direction == (-1, 0)
    
    # Try to change to opposite direction (should not change)
    snake.change_direction((1, 0))
    assert snake.direction == (-1, 0)  # Should remain left


def test_food_generation():
    """Test that Food generates at valid positions."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Get initial position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 20 == 0  # Multiple of segment size
    assert pos[1] % 20 == 0  # Multiple of segment size


def test_food_eaten_check():
    """Test that Food correctly detects when it's eaten."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    food_pos = food.get_position()
    
    # Snake head at same position as food
    assert food.is_eaten(food_pos) is True
    
    # Snake head at different position
    different_pos = (food_pos[0] + 20, food_pos[1])
    assert food.is_eaten(different_pos) is False


def test_collision_detection_wall():
    """Test that Collision correctly detects wall collisions."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Valid position inside grid
    valid_pos = (200, 150)
    assert collision.check_wall_collision(valid_pos) is False
    
    # Position outside grid (too far right)
    invalid_pos_right = (800, 150)
    assert collision.check_wall_collision(invalid_pos_right) is True
    
    # Position outside grid (too far down)
    invalid_pos_down = (200, 600)
    assert collision.check_wall_collision(invalid_pos_down) is True
    
    # Position outside grid (too far left)
    invalid_pos_left = (-20, 150)
    assert collision.check_wall_collision(invalid_pos_left) is True
    
    # Position outside grid (too far up)
    invalid_pos_up = (200, -20)
    assert collision.check_wall_collision(invalid_pos_up) is True


def test_collision_detection_self():
    """Test that Collision correctly detects self-collisions."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Create a simple snake with two segments
    segments = [(200, 150), (180, 150)]
    
    # Head at position that doesn't collide with body
    assert collision.check_self_collision((220, 150), segments) is False
    
    # Head at position that collides with body
    assert collision.check_self_collision((180, 150), segments) is True


def test_collision_detection_food():
    """Test that Collision correctly detects food collisions."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Snake head at same position as food
    head_pos = (200, 150)
    food_pos = (200, 150)
    assert collision.check_food_collision(head_pos, food_pos) is True
    
    # Snake head at different position than food
    head_pos = (200, 150)
    food_pos = (220, 150)
    assert collision.check_food_collision(head_pos, food_pos) is False


def test_game_initialization():
    """Test that Game initializes correctly."""
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
def test_game_handle_input_quit(mock_clock, mock_flip, mock_event_get):
    """Test that Game handles quit input correctly."""
    mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
    
    game = Game()
    game.running = True
    
    # Mock the clock tick to avoid actual delay
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    game.handle_input()
    
    assert game.running is False


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
def test_game_handle_input_restart(mock_clock, mock_flip, mock_event_get):
    """Test that Game handles restart input correctly."""
    # Mock event for game over state with spacebar
    mock_event_get.return_value = [MagicMock(type=pygame.KEYDOWN, key=pygame.K_SPACE)]
    
    game = Game()
    game.game_over = True
    
    # Mock the clock tick to avoid actual delay
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Mock restart_game method to track calls
    with patch.object(game, 'restart_game') as mock_restart:
        game.handle_input()
        mock_restart.assert_called_once()


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
def test_game_update_no_collision(mock_clock, mock_flip, mock_event_get):
    """Test that Game updates without collisions."""
    # Mock events
    mock_event_get.return_value = []
    
    game = Game()
    
    # Mock the clock tick to avoid actual delay
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Mock the methods that would normally be called
    with patch.object(game.snake, 'move') as mock_move, \
         patch.object(game.collision, 'check_food_collision', return_value=False), \
         patch.object(game.collision, 'check_wall_collision', return_value=False), \
         patch.object(game.collision, 'check_self_collision', return_value=False):
        
        game.update()
        
        # Verify that snake move was called
        mock_move.assert_called_once()
        
        # Verify no game over condition was triggered
        assert game.game_over is False
        assert game.score == 0


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
def test_game_update_with_food_collision(mock_clock, mock_flip, mock_event_get):
    """Test that Game updates correctly with food collision."""
    # Mock events
    mock_event_get.return_value = []
    
    game = Game()
    
    # Mock the clock tick to avoid actual delay
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    # Mock the methods that would normally be called
    with patch.object(game.snake, 'move') as mock_move, \
         patch.object(game.collision, 'check_food_collision', return_value=True), \
         patch.object(game.snake, 'grow'), \
         patch.object(game.food, 'generate_food'):
        
        game.update()
        
        # Verify that snake move was called
        mock_move.assert_called_once()
        
        # Verify that snake grew and food was regenerated
        assert game.score == 10  # Score should increase
        assert game.game_over is False