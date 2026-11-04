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
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_game_initialization_with_custom_parameters():
    """Test that the Game class can be initialized with custom parameters."""
    game = Game(screen_width=1000, screen_height=800, segment_size=30)
    
    assert game.screen_width == 1000
    assert game.screen_height == 800
    assert game.segment_size == 30
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_initialization():
    """Test that the Snake class can be initialized with default parameters."""
    initial_pos = (100, 100)
    snake = Snake(initial_position=initial_pos)
    
    assert snake.head == initial_pos
    assert snake.direction == (1, 0)  # Default direction is right
    assert len(snake.body) == 1


def test_snake_initialization_with_custom_segment_size():
    """Test that the Snake class can be initialized with a custom segment size."""
    initial_pos = (100, 100)
    snake = Snake(initial_position=initial_pos, segment_size=30)
    
    assert snake.segment_size == 30
    assert snake.head == initial_pos
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized with default parameters."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert hasattr(food, 'position')
    assert hasattr(food, 'rect')


def test_food_initialization_with_custom_segment_size():
    """Test that the Food class can be initialized with a custom segment size."""
    food = Food(grid_width=40, grid_height=30, segment_size=30)
    
    assert food.segment_size == 30
    assert food.grid_width == 40
    assert food.grid_height == 30


def test_collision_initialization():
    """Test that the Collision class can be initialized with default parameters."""
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20


def test_collision_initialization_with_custom_segment_size():
    """Test that the Collision class can be initialized with a custom segment size."""
    collision = Collision(screen_width=800, screen_height=600, segment_size=30)
    
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 30


def test_snake_move():
    """Test that the Snake can move in the default direction."""
    initial_pos = (100, 100)
    snake = Snake(initial_position=initial_pos)
    
    # Store original head position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved right (default direction)
    expected_new_head = (original_head[0] + snake.segment_size, original_head[1])
    assert snake.head == expected_new_head


def test_snake_change_direction():
    """Test that the Snake can change its direction."""
    initial_pos = (100, 100)
    snake = Snake(initial_position=initial_pos)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Change direction to left
    snake.change_direction((-1, 0))
    assert snake.direction == (-1, 0)
    
    # Try to reverse direction (should not work)
    snake.change_direction((1, 0))
    assert snake.direction == (-1, 0)  # Should remain left


def test_snake_grow():
    """Test that the Snake can grow when called."""
    initial_pos = (100, 100)
    snake = Snake(initial_position=initial_pos)
    
    # Store original body length
    original_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Body should have increased by one
    assert len(snake.body) == original_length + 1
    
    # Last segment should be at the same position as the old tail
    assert snake.body[-1] == snake.body[-2]


def test_food_generation():
    """Test that Food can generate a new position."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Store original position
    original_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (probabilistically)
    # We're just checking that it was updated
    assert food.position != original_position


def test_collision_detection_no_collision():
    """Test that collision detection returns 'none' when no collision occurs."""
    game = Game()
    
    # Set snake at center (no collision expected)
    game.snake = Snake(initial_position=(400, 300))
    
    # Set food away from snake
    game.food = Food(grid_width=40, grid_height=30, segment_size=20)
    game.food.position = (200, 200)
    game.food.rect.x = 200
    game.food.rect.y = 200
    
    # Check for collision
    collision_result = game.collision.check_collision(game.snake, game.food)
    
    assert collision_result == "none"


def test_collision_detection_food_collision():
    """Test that collision detection correctly identifies food collision."""
    game = Game()
    
    # Position snake at food location
    game.snake = Snake(initial_position=(200, 200))
    game.food = Food(grid_width=40, grid_height=30, segment_size=20)
    game.food.position = (200, 200)
    game.food.rect.x = 200
    game.food.rect.y = 200
    
    # Check for collision
    collision_result = game.collision.check_collision(game.snake, game.food)
    
    assert collision_result == "food"


def test_collision_detection_wall_collision():
    """Test that collision detection correctly identifies wall collision."""
    game = Game()
    
    # Position snake at edge (out of bounds)
    game.snake = Snake(initial_position=(-10, 300))
    
    # Check for collision
    collision_result = game.collision.check_collision(game.snake, game.food)
    
    assert collision_result == "wall"


def test_collision_detection_self_collision():
    """Test that collision detection correctly identifies self collision."""
    game = Game()
    
    # Create a snake that will collide with itself
    game.snake = Snake(initial_position=(400, 300))
    
    # Make snake turn around to hit itself
    game.snake.change_direction((0, 1))  # Move down
    game.snake.move()
    game.snake.change_direction((1, 0))  # Move right
    game.snake.move()
    game.snake.change_direction((0, -1))  # Move up
    game.snake.move()
    
    # Now snake head should be at same position as second segment
    # So let's manually set this condition for test
    game.snake._segments = [(400, 300), (400, 320)]  # Head at (400, 300), second segment at (400, 320)
    game.snake._segments[0] = (400, 320)  # Head now overlaps with second segment
    
    # Check for collision
    collision_result = game.collision.check_collision(game.snake, game.food)
    
    assert collision_result == "self"


@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
def test_game_run_game(mock_event_get, mock_clock, mock_display_mode):
    """Test that the game can run and return proper exit codes."""
    # Mock pygame functions
    mock_display_mode.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    game = Game()
    
    # Mock the drawing method to avoid actual rendering
    with patch.object(game, '_draw'):
        result = game.run_game()
        
    assert result == "quit"


@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
def test_game_run_game_game_over(mock_event_get, mock_clock, mock_display_mode):
    """Test that the game correctly reports game over."""
    # Mock pygame functions
    mock_display_mode.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    
    # Mock event queue to simulate snake hitting itself
    mock_event_get.return_value = [
        MagicMock(type=pygame.KEYDOWN, key=pygame.K_UP),
        MagicMock(type=pygame.KEYDOWN, key=pygame.K_LEFT)
    ]
    
    game = Game()
    
    # Mock the drawing method to avoid actual rendering
    with patch.object(game, '_draw'):
        # Simulate snake hitting itself by modifying the snake body
        game.snake._segments = [(400, 300), (420, 300)]
        game.snake._segments[0] = (420, 300)  # Head overlapping with body
        
        result = game.run_game()
        
    assert result == "game_over"