"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic functions as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """
    Test that the Game class can be initialized correctly.
    
    This test verifies that the Game object is created with the expected
    default values and that all required components are properly set up.
    """
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify basic properties are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0
    
    # Verify that game objects are initialized as None
    assert game.snake is None
    assert game.food is None
    assert game.collision is None
    
    # Clean up pygame
    pygame.quit()


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This test verifies that the snake can move in different directions
    and that its segments are updated correctly.
    """
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Verify initial state
    assert snake.get_head_position() == initial_position
    assert len(snake.get_all_segments()) == 1
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify the snake moved right
    head_position = snake.get_head_position()
    assert head_position == (120, 100)
    
    # Move the snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Verify the snake moved down
    head_position = snake.get_head_position()
    assert head_position == (120, 120)
    
    # Clean up pygame
    pygame.quit()


def test_food_generation():
    """
    Test food generation functionality.
    
    This test verifies that food can be generated at random positions
    within the grid boundaries.
    """
    # Initialize pygame for testing
    pygame.init()
    
    # Create food with specific grid dimensions
    grid_width = 10
    grid_height = 10
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Verify initial food position
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    
    # Verify position is within grid bounds
    x, y = position
    assert 0 <= x < grid_width * segment_size
    assert 0 <= y < grid_height * segment_size
    
    # Generate new food and verify it's different
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Positions might be the same, but we verify the method executes
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    
    # Clean up pygame
    pygame.quit()


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test verifies that collision detection works for food, boundaries,
    and self-collision scenarios.
    """
    # Initialize pygame for testing
    pygame.init()
    
    # Create game components
    grid_width = 10
    grid_height = 10
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create a snake at the center
    center_x = grid_width * segment_size // 2
    center_y = grid_height * segment_size // 2
    snake = Snake((center_x, center_y), segment_size)
    
    # Create food at a known position
    food = Food(grid_width, grid_height, segment_size)
    food.position = (center_x, center_y)  # Place food where snake is
    
    # Test collision with food
    assert collision.check_collision_with_food(snake, food) is True
    
    # Create food at a different position
    food.position = (center_x + 40, center_y)  # Two segments away
    assert collision.check_collision_with_food(snake, food) is False
    
    # Test boundary collision (snake at edge)
    snake_at_edge = Snake((0, center_y), segment_size)
    assert collision.check_collision_with_boundaries(snake_at_edge) is True
    
    # Test self collision (snake with no segments)
    snake_no_segments = Snake((center_x, center_y), segment_size)
    assert collision.check_collision_with_self(snake_no_segments) is False
    
    # Clean up pygame
    pygame.quit()


def test_runtime_wiring():
    """
    Test that the runtime entry point can be imported and executed.
    
    This test verifies that the main entry point can be imported without
    errors and that the core game components can be instantiated.
    """
    # Test that all required modules can be imported
    try:
        from python_snake_game import Game, Snake, Food, Collision
        assert Game is not None
        assert Snake is not None
        assert Food is not None
        assert Collision is not None
    except ImportError as e:
        raise AssertionError(f"Failed to import required modules: {e}")
    
    # Test that we can create instances of core classes
    try:
        game = Game()
        snake = Snake((100, 100))
        food = Food(10, 10)
        collision = Collision(10, 10)
        
        # Verify they're properly instantiated
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
    except Exception as e:
        raise AssertionError(f"Failed to instantiate core game components: {e}")