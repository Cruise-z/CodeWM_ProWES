"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object can be initialized correctly."""
    # Initialize pygame before creating Game instance
    pygame.init()
    
    # Create a Game instance with default parameters
    game = Game()
    
    # Verify that game components are properly initialized
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_screen')
    assert hasattr(game, '_game_running')
    assert hasattr(game, '_score')
    
    # Clean up pygame
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame
    pygame.init()
    
    # Create a snake at a known position
    initial_pos = (5, 5)
    snake = Snake(initial_pos, initial_length=3)
    
    # Verify initial segments
    segments = snake.segments
    assert len(segments) == 3
    assert segments[0] == initial_pos  # Head should be at initial position
    assert segments[1] == (4, 5)      # Second segment should be one step left
    assert segments[2] == (3, 5)      # Third segment should be two steps left
    
    # Move the snake
    snake.move()
    
    # Verify new head position
    new_head = snake.head
    assert new_head == (6, 5)  # Should have moved one step right
    
    # Clean up pygame
    pygame.quit()


def test_food_generation():
    """Test food generation logic."""
    # Initialize pygame
    pygame.init()
    
    # Create food with specific dimensions
    screen_width = 800
    screen_height = 600
    cell_size = 20
    food = Food(screen_width, screen_height, cell_size)
    
    # Verify initial position is set
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    
    # Verify position is within valid grid bounds
    max_x = screen_width // cell_size - 1
    max_y = screen_height // cell_size - 1
    assert 0 <= pos[0] <= max_x
    assert 0 <= pos[1] <= max_y
    
    # Clean up pygame
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection logic."""
    # Initialize pygame
    pygame.init()
    
    # Test parameters
    screen_width = 800
    screen_height = 600
    cell_size = 20
    
    # Create a snake and food for testing
    snake = Snake((5, 5))
    food = Food(screen_width, screen_height, cell_size)
    
    # Test no collision case
    collision_result = Collision.check_collision(
        snake_head=(10, 10),
        food_position=(20, 20),
        screen_width=screen_width,
        screen_height=screen_height,
        cell_size=cell_size,
        snake_segments=[(5, 5)]
    )
    
    assert collision_result == 'none'
    
    # Test wall collision case
    collision_result = Collision.check_collision(
        snake_head=(-1, 5),
        food_position=(20, 20),
        screen_width=screen_width,
        screen_height=screen_height,
        cell_size=cell_size,
        snake_segments=[(5, 5)]
    )
    
    assert collision_result == 'wall'
    
    # Test self collision case
    collision_result = Collision.check_collision(
        snake_head=(5, 5),
        food_position=(20, 20),
        screen_width=screen_width,
        screen_height=screen_height,
        cell_size=cell_size,
        snake_segments=[(5, 5)]
    )
    
    assert collision_result == 'self'
    
    # Test food collision case
    collision_result = Collision.check_collision(
        snake_head=(20, 20),
        food_position=(20, 20),
        screen_width=screen_width,
        screen_height=screen_height,
        cell_size=cell_size,
        snake_segments=[(5, 5)]
    )
    
    assert collision_result == 'food'
    
    # Clean up pygame
    pygame.quit()


def test_game_run_wiring():
    """Test that the basic game wiring works without errors."""
    # This test ensures that all modules can be imported and connected properly
    # It's a smoke test for the overall structure
    
    # Import all required modules
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Verify that classes can be instantiated
    game = Game(800, 600, 20)
    snake = Snake((10, 10))
    food = Food(800, 600, 20)
    collision = Collision()
    
    # Verify that methods exist (we're not calling them to avoid side effects)
    assert hasattr(game, 'run_game')
    assert hasattr(snake, 'move')
    assert hasattr(snake, 'grow')
    assert hasattr(food, 'generate_food')
    assert hasattr(collision, 'check_collision')
    
    # Verify that the modules can be imported in the expected way
    import python_snake_game
    assert hasattr(python_snake_game, 'Game')
    assert hasattr(python_snake_game, 'Snake')
    assert hasattr(python_snake_game, 'Food')
    assert hasattr(python_snake_game, 'Collision')
    
    # Note: We don't actually run the game here to avoid side effects
    # This test just verifies that the wiring is correct