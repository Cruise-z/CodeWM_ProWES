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
    """Test that the Game class can be initialized properly."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a Game instance with default parameters
        game = Game()
        
        # Verify that game components are properly initialized
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_score')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_clock')
        
        # Verify snake properties
        assert isinstance(game._snake, Snake)
        assert hasattr(game._snake, '_segments')
        assert hasattr(game._snake, '_direction')
        
        # Verify food properties
        assert isinstance(game._food, Food)
        assert hasattr(game._food, '_position')
        
        # Verify initial game state
        assert game._score == 0
        assert game._game_over is False
        assert game._fps == 10
        
    finally:
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create a snake at a known position
        initial_pos = (100, 100)
        snake = Snake(initial_pos, initial_length=3)
        
        # Verify initial segments
        segments = snake.segments
        assert len(segments) == 3
        assert segments[0] == initial_pos  # Head
        assert segments[1] == (90, 100)    # First body segment
        assert segments[2] == (80, 100)    # Second body segment
        
        # Move the snake
        snake.move()
        
        # Verify new head position
        new_segments = snake.segments
        assert new_segments[0] == (110, 100)  # Head moved right
        
        # Verify body segments shifted
        assert new_segments[1] == initial_pos     # Previous head becomes body
        assert new_segments[2] == (90, 100)       # Previous body becomes tail
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create food with specific screen dimensions
        screen_width = 800
        screen_height = 600
        cell_size = 20
        food = Food(screen_width, screen_height, cell_size)
        
        # Verify food properties
        assert hasattr(food, '_position')
        assert hasattr(food, '_screen_width')
        assert hasattr(food, '_screen_height')
        assert hasattr(food, '_cell_size')
        
        # Verify initial position is within bounds
        pos = food.position
        assert 0 <= pos[0] < screen_width
        assert 0 <= pos[1] < screen_height
        assert pos[0] % cell_size == 0
        assert pos[1] % cell_size == 0
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Test wall collision
        head_pos = (-10, 100)  # Outside left boundary
        screen_width = 800
        screen_height = 600
        cell_size = 20
        
        result = Collision.check_wall_collision(
            head_pos, screen_width, screen_height, cell_size
        )
        assert result is True
        
        # Test inside boundary (should not collide)
        head_pos = (100, 100)  # Inside boundaries
        result = Collision.check_wall_collision(
            head_pos, screen_width, screen_height, cell_size
        )
        assert result is False
        
        # Test self collision
        snake_segments = [(100, 100), (90, 100), (80, 100)]
        head_pos = (100, 100)  # Head collides with body
        
        result = Collision.check_self_collision(head_pos, snake_segments)
        assert result is True
        
        # Test no self collision
        head_pos = (150, 150)  # No collision with body
        result = Collision.check_self_collision(head_pos, snake_segments)
        assert result is False
        
        # Test food collision
        snake_head = (100, 100)
        food_pos = (100, 100)
        result = Collision.check_food_collision(snake_head, food_pos)
        assert result is True
        
        # Test no food collision
        snake_head = (100, 100)
        food_pos = (120, 120)
        result = Collision.check_food_collision(snake_head, food_pos)
        assert result is False
        
    finally:
        pygame.quit()


def test_basic_runtime_wiring():
    """Test that the main modules can be imported and used together."""
    # This test ensures that the core modules can be imported and work together
    # without any import errors or circular dependencies
    
    # Import all required modules
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Verify all classes can be instantiated
    game = Game()
    snake = Snake((100, 100))
    food = Food(800, 600)
    collision = Collision()
    
    # Verify instances exist
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None
    
    # Verify that the modules are properly exposed through the package
    import python_snake_game
    assert hasattr(python_snake_game, 'Game')
    assert hasattr(python_snake_game, 'Snake')
    assert hasattr(python_snake_game, 'Food')
    assert hasattr(python_snake_game, 'Collision')