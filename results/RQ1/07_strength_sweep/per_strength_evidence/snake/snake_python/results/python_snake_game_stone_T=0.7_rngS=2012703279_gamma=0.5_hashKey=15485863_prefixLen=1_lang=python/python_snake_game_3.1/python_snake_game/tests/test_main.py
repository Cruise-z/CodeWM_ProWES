"""
Protocol-level test for the Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the Snake Game implementation. It ensures that the main components
can be imported and used correctly without requiring a graphical environment.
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
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert not game.running
    assert game.score == 0


def test_game_initialization_with_custom_parameters():
    """Test that the Game class can be initialized with custom parameters."""
    game = Game(screen_width=1000, screen_height=800, segment_size=10)
    
    assert game.screen_width == 1000
    assert game.screen_height == 800
    assert game.segment_size == 10
    assert game.grid_width == 100
    assert game.grid_height == 80


def test_snake_initialization():
    """Test that the Snake class can be initialized with default parameters."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    assert snake.head == initial_pos
    assert snake.direction == (1, 0)  # Start moving right
    assert len(snake.body) == 1


def test_snake_initialization_with_custom_segment_size():
    """Test that the Snake class can be initialized with a custom segment size."""
    initial_pos = (20, 20)
    snake = Snake(initial_pos, segment_size=30)
    
    assert snake.segment_size == 30
    assert snake.head == initial_pos


def test_food_initialization():
    """Test that the Food class can be initialized with default parameters."""
    food = Food(grid_width=40, grid_height=30)
    
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert isinstance(food.position, tuple)
    assert isinstance(food.rect, type(MagicMock().rect))


def test_food_initialization_with_custom_segment_size():
    """Test that the Food class can be initialized with a custom segment size."""
    food = Food(grid_width=20, grid_height=15, segment_size=10)
    
    assert food.segment_size == 10
    assert food.grid_width == 20
    assert food.grid_height == 15


def test_collision_check_food_collision():
    """Test the food collision detection logic."""
    # Create a snake at position (20, 20) with segment size 20
    snake = Snake((20, 20), segment_size=20)
    
    # Create food at position (20, 20) with segment size 20
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    food.position = (20, 20)
    food.rect.x = 20
    food.rect.y = 20
    
    # Should collide
    assert Collision.check_food_collision(snake, food) is True
    
    # Move food away
    food.position = (60, 60)
    food.rect.x = 60
    food.rect.y = 60
    
    # Should not collide
    assert Collision.check_food_collision(snake, food) is False


def test_collision_check_self_collision():
    """Test the self collision detection logic."""
    # Create a snake with body segments
    snake = Snake((20, 20), segment_size=20)
    snake._segments = [(20, 20), (40, 20), (60, 20)]  # Head, then two body segments
    
    # Should not collide with itself initially
    assert Collision.check_self_collision(snake) is False
    
    # Make head collide with body
    snake._segments[0] = (40, 20)  # Move head to same position as second segment
    
    # Should collide with itself
    assert Collision.check_self_collision(snake) is True


def test_collision_check_boundary_collision():
    """Test the boundary collision detection logic."""
    snake = Snake((100, 100), segment_size=20)
    
    # Within boundaries
    assert Collision.check_boundary_collision(snake, 800, 600) is False
    
    # Out of left boundary
    snake._segments[0] = (-10, 100)
    assert Collision.check_boundary_collision(snake, 800, 600) is True
    
    # Out of right boundary
    snake._segments[0] = (810, 100)
    assert Collision.check_boundary_collision(snake, 800, 600) is True
    
    # Out of top boundary
    snake._segments[0] = (100, -10)
    assert Collision.check_boundary_collision(snake, 800, 600) is True
    
    # Out of bottom boundary
    snake._segments[0] = (100, 610)
    assert Collision.check_boundary_collision(snake, 800, 600) is True


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
def test_game_run_game(mock_clock, mock_display, mock_init):
    """Test that the game can be run (without actually running the full game loop)."""
    # Mock the pygame objects
    mock_display.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    
    game = Game()
    
    # Mock the update_game_state and draw methods to avoid actual rendering
    with patch.object(game, 'update_game_state') as mock_update, \
         patch.object(game, 'draw') as mock_draw:
        
        # Mock the pygame event queue to return a quit event immediately
        with patch('pygame.event.get') as mock_events:
            mock_events.return_value = [MagicMock(type=pygame.QUIT)]
            
            # Run the game
            result = game.run_game()
            
            # Verify that the result indicates a quit
            assert result == "quit"
            
            # Verify that pygame was initialized
            mock_init.assert_called_once()
            
            # Verify that display was set up
            mock_display.assert_called_once_with((800, 600))
            
            # Verify that clock was created
            mock_clock.assert_called_once()
            
            # Verify that update and draw were called
            mock_update.assert_called_once()
            mock_draw.assert_called_once()


def test_game_reset():
    """Test that the game can be reset to its initial state."""
    game = Game()
    
    # Modify some game state
    game.score = 50
    game.running = True
    game.snake._segments = [(100, 100), (80, 100), (60, 100)]
    
    # Reset the game
    game.reset_game()
    
    # Verify that the game state is reset
    assert game.score == 0
    assert game.running is True
    assert game.snake.head == (200, 150)  # Center of screen with default segment size
    assert game.snake.direction == (1, 0)  # Should start moving right
    assert len(game.snake.body) == 1  # Should have only one segment


def test_snake_move():
    """Test that the snake can move in different directions."""
    snake = Snake((100, 100), segment_size=20)
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (120, 100)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (120, 120)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (100, 120)
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (100, 100)


def test_snake_grow():
    """Test that the snake can grow when instructed."""
    snake = Snake((100, 100), segment_size=20)
    
    # Initial state
    assert len(snake.body) == 1
    initial_head = snake.head
    
    # Grow the snake
    snake.grow()
    
    # Should now have two segments
    assert len(snake.body) == 2
    assert snake.body[-1] == initial_head  # Last segment should be at the original head position


def test_snake_change_direction():
    """Test that the snake can change direction properly."""
    snake = Snake((100, 100), segment_size=20)
    
    # Initial direction should be right
    assert snake.direction == (1, 0)
    
    # Change to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to reverse direction (should not work)
    snake.change_direction((0, 1))  # Trying to go down
    assert snake.direction == (0, -1)  # Should remain up
    
    # Change to left
    snake.change_direction((-1, 0))
    assert snake.direction == (-1, 0)
    
    # Change to down
    snake.change_direction((0, 1))
    assert snake.direction == (0, 1)


def test_food_generate_food():
    """Test that food can generate a new position."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store initial position
    initial_pos = food.position
    
    # Generate new food position
    food.generate_food()
    
    # Position should be different (though technically possible to be the same)
    # We'll just check that it's still within valid bounds
    assert 0 <= food.position[0] // 20 < 40
    assert 0 <= food.position[1] // 20 < 30


def test_snake_get_rect():
    """Test that the snake can create rect objects for drawing."""
    snake = Snake((100, 100), segment_size=20)
    
    rect = snake.get_rect((100, 100))
    
    assert rect.x == 100
    assert rect.y == 100
    assert rect.width == 20
    assert rect.height == 20


def test_food_get_rect():
    """Test that the food can create rect objects for drawing."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    food.position = (100, 100)
    food.rect.x = 100
    food.rect.y = 100
    
    rect = food.get_rect()
    
    assert rect.x == 100
    assert rect.y == 100
    assert rect.width == 20
    assert rect.height == 20