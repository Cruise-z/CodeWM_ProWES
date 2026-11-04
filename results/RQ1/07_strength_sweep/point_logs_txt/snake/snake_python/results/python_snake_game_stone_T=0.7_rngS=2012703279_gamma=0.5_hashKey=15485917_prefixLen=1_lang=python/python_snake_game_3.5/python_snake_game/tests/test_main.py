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
    
    try:
        # Create a Game instance with default parameters
        game = Game()
        
        # Verify that game components are properly initialized
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_screen')
        assert hasattr(game, '_game_running')
        assert hasattr(game, '_score')
        
        # Verify snake and food are properly created
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        
        # Verify initial game state
        assert game._game_running == False
        assert game._score == 0
        
    finally:
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a snake at a known position
        initial_pos = (5, 5)
        snake = Snake(initial_pos, initial_length=3)
        
        # Store initial segments
        original_segments = snake.segments
        
        # Move the snake
        snake.move()
        
        # Check that the snake moved correctly
        # Head should have moved one step in current direction (right)
        expected_head = (6, 5)
        assert snake.head == expected_head
        
        # Check that the body shifted properly
        # Original segments were [(5,5), (4,5), (3,5)]
        # After moving right, should be [(6,5), (5,5), (4,5)]
        expected_segments = [(6, 5), (5, 5), (4, 5)]
        assert snake.segments == expected_segments
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation logic."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create a food instance
        screen_width = 800
        screen_height = 600
        cell_size = 20
        food = Food(screen_width, screen_height, cell_size)
        
        # Verify food was generated
        assert food is not None
        assert hasattr(food, '_position')
        
        # Check that position is within bounds
        pos = food.position
        max_x = screen_width // cell_size - 1
        max_y = screen_height // cell_size - 1
        assert 0 <= pos[0] <= max_x
        assert 0 <= pos[1] <= max_y
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection logic."""
    # Initialize pygame
    pygame.init()
    
    try:
        # Create test data
        screen_width = 800
        screen_height = 600
        cell_size = 20
        
        # Test case 1: No collision
        snake_head = (5, 5)
        food_position = (10, 10)
        snake_segments = [(5, 5), (4, 5), (3, 5)]
        
        collision_result = Collision.check_collision(
            snake_head=snake_head,
            food_position=food_position,
            screen_width=screen_width,
            screen_height=screen_height,
            cell_size=cell_size,
            snake_segments=snake_segments
        )
        assert collision_result == 'none'
        
        # Test case 2: Food collision
        snake_head = (10, 10)
        food_position = (10, 10)
        
        collision_result = Collision.check_collision(
            snake_head=snake_head,
            food_position=food_position,
            screen_width=screen_width,
            screen_height=screen_height,
            cell_size=cell_size,
            snake_segments=snake_segments
        )
        assert collision_result == 'food'
        
        # Test case 3: Wall collision
        snake_head = (-1, 5)
        food_position = (10, 10)
        
        collision_result = Collision.check_collision(
            snake_head=snake_head,
            food_position=food_position,
            screen_width=screen_width,
            screen_height=screen_height,
            cell_size=cell_size,
            snake_segments=snake_segments
        )
        assert collision_result == 'wall'
        
    finally:
        pygame.quit()


def test_basic_runtime_wiring():
    """Test that the basic runtime wiring works without errors."""
    # This test ensures that all modules can be imported and used together
    # as specified in the protocol
    
    # Import all required modules
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Verify all classes can be instantiated
    snake = Snake((10, 10))
    food = Food(800, 600)
    collision = Collision()
    game = Game()
    
    # Verify they exist and are of correct types
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    assert isinstance(game, Game)
    
    # Verify that the modules can be imported from the package
    from python_snake_game import Game as GameFromPackage
    from python_snake_game import Snake as SnakeFromPackage
    from python_snake_game import Food as FoodFromPackage
    from python_snake_game import Collision as CollisionFromPackage
    
    assert GameFromPackage is Game
    assert SnakeFromPackage is Snake
    assert FoodFromPackage is Food
    assert CollisionFromPackage is Collision