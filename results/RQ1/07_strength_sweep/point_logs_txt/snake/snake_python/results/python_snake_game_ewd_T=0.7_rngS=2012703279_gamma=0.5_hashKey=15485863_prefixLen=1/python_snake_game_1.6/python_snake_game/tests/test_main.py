"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without requiring a graphical environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all core modules can be imported successfully."""
    # This test ensures that the imports work correctly
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    assert snake.get_head_position() == initial_pos
    assert snake.direction == (1, 0)  # Default direction is right
    assert len(snake.get_segments()) == 1


def test_snake_movement():
    """Test that Snake moves correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Move the snake
    snake.move()
    
    # Head should have moved right by segment size
    expected_head = (120, 100)
    assert snake.get_head_position() == expected_head


def test_snake_growth():
    """Test that Snake grows when instructed."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Record initial segments
    initial_segments = snake.get_segments()
    
    # Grow the snake
    snake.grow()
    
    # Should have one more segment
    assert len(snake.get_segments()) == len(initial_segments) + 1
    
    # Last segment should be at the same position as the previous tail
    assert snake.get_segments()[-1] == initial_segments[-1]


def test_food_generation():
    """Test that Food generates at valid positions."""
    grid_size = (800, 600)
    segment_size = 20
    food = Food(grid_size, segment_size)
    
    pos = food.get_position()
    
    # Position should be within grid bounds
    assert 0 <= pos[0] < grid_size[0]
    assert 0 <= pos[1] < grid_size[1]
    
    # Position should be aligned to grid cells
    assert pos[0] % segment_size == 0
    assert pos[1] % segment_size == 0


def test_collision_detection_wall():
    """Test wall collision detection."""
    grid_size = (800, 600)
    segment_size = 20
    collision = Collision(grid_size, segment_size)
    
    # Test position inside grid - should not collide
    inside_pos = (100, 100)
    assert not collision.check_wall_collision(inside_pos)
    
    # Test position outside grid - should collide
    outside_pos = (-10, 100)
    assert collision.check_wall_collision(outside_pos)
    
    outside_pos = (810, 100)
    assert collision.check_wall_collision(outside_pos)
    
    outside_pos = (100, -10)
    assert collision.check_wall_collision(outside_pos)
    
    outside_pos = (100, 610)
    assert collision.check_wall_collision(outside_pos)


def test_collision_detection_self():
    """Test self collision detection."""
    grid_size = (800, 600)
    segment_size = 20
    collision = Collision(grid_size, segment_size)
    
    # Create a simple snake with a few segments
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    
    # Test head position not colliding with body
    head_pos = (120, 100)
    assert not collision.check_self_collision(head_pos, snake_segments)
    
    # Test head position colliding with body
    head_pos = (100, 100)
    assert collision.check_self_collision(head_pos, snake_segments)


def test_collision_detection_food():
    """Test food collision detection."""
    grid_size = (800, 600)
    segment_size = 20
    collision = Collision(grid_size, segment_size)
    
    # Test head position matching food position
    head_pos = (100, 100)
    food_pos = (100, 100)
    assert collision.check_food_collision(head_pos, food_pos)
    
    # Test head position not matching food position
    head_pos = (100, 100)
    food_pos = (120, 100)
    assert not collision.check_food_collision(head_pos, food_pos)


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.quit')
def test_game_initialization(mock_quit, mock_display, mock_init):
    """Test that Game initializes correctly."""
    screen_size = (800, 600)
    segment_size = 20
    
    game = Game(screen_size, segment_size)
    
    # Verify game objects were created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.game_over is False
    assert game.clock is not None


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.quit')
def test_game_handle_input(mock_quit, mock_display, mock_init):
    """Test that Game handles input correctly."""
    game = Game()
    
    # Mock the key press scenario
    with patch('pygame.key.get_pressed') as mock_keys:
        # Simulate pressing UP arrow key
        mock_keys.return_value = {
            pygame.K_UP: True,
            pygame.K_DOWN: False,
            pygame.K_LEFT: False,
            pygame.K_RIGHT: False
        }
        
        # Call handle_input
        game.handle_input()
        
        # Direction should be changed to up
        assert game.snake.direction == (0, -1)


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.quit')
def test_game_update_no_collision(mock_quit, mock_display, mock_init):
    """Test that Game updates without collisions."""
    game = Game()
    
    # Set initial state
    game.snake = Snake((100, 100))
    
    # Mock the food position to avoid actual food collision
    game.food.position = (200, 100)
    
    # Mock the collision detection to return no collisions
    with patch.object(game.collision, 'check_wall_collision', return_value=False):
        with patch.object(game.collision, 'check_self_collision', return_value=False):
            with patch.object(game.collision, 'check_food_collision', return_value=False):
                game.update()
                
                # Snake should have moved
                assert game.snake.get_head_position() == (120, 100)
                
                # Score should remain unchanged
                assert game.score == 0
                
                # Game should not be over
                assert game.game_over is False


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.quit')
def test_game_update_with_food_collision(mock_quit, mock_display, mock_init):
    """Test that Game updates with food collision."""
    game = Game()
    
    # Set initial state
    game.snake = Snake((100, 100))
    
    # Mock the food position to match snake head
    game.food.position = (100, 100)
    
    # Mock the collision detection to return food collision
    with patch.object(game.collision, 'check_wall_collision', return_value=False):
        with patch.object(game.collision, 'check_self_collision', return_value=False):
            with patch.object(game.collision, 'check_food_collision', return_value=True):
                game.update()
                
                # Snake should have grown
                assert len(game.snake.get_segments()) == 2
                
                # Score should increase
                assert game.score == 10
                
                # Game should not be over
                assert game.game_over is False