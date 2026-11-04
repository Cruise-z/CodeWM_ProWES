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
    """Test that the Game class can be initialized correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a Game instance with default parameters
        game = Game()
        
        # Verify that the game components are properly initialized
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_screen_width')
        assert hasattr(game, '_screen_height')
        assert hasattr(game, '_cell_size')
        
        # Verify snake initialization
        assert isinstance(game._snake, Snake)
        
        # Verify food initialization
        assert isinstance(game._food, Food)
        
        # Verify collision handler initialization
        assert isinstance(game._collision, Collision)
        
        # Verify default screen dimensions
        assert game._screen_width == 800
        assert game._screen_height == 600
        assert game._cell_size == 20
        
    finally:
        pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a snake at a known position
        snake = Snake(initial_position=(100, 100), initial_length=3)
        
        # Get initial body
        initial_body = snake.get_body()
        assert len(initial_body) == 3
        
        # Move the snake
        snake.move()
        
        # Check that the body has updated correctly
        new_body = snake.get_body()
        assert len(new_body) == 3  # Length should remain the same without growth
        
        # Check that the head has moved one cell to the right (default direction)
        expected_head = (120, 100)  # 100 + 20 (cell size) = 120
        actual_head = snake.get_head()
        assert actual_head == expected_head
        
    finally:
        pygame.quit()


def test_food_generation():
    """Test food generation logic."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a snake and food
        snake = Snake(initial_position=(100, 100), initial_length=1)
        food = Food(screen_width=800, screen_height=600, cell_size=20)
        
        # Generate food
        food.generate_food(snake.get_body())
        
        # Check that food was generated
        assert not food.is_eaten()
        
        # Check that food position is valid
        pos = food.get_position()
        assert isinstance(pos, tuple)
        assert len(pos) == 2
        assert pos[0] % 20 == 0  # Should be aligned to cell size
        assert pos[1] % 20 == 0  # Should be aligned to cell size
        
    finally:
        pygame.quit()


def test_collision_detection():
    """Test basic collision detection logic."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Test collision with food
        snake_head = (100, 100)
        food_position = (100, 100)
        collision = Collision()
        
        result = Collision.check_collision_with_food(snake_head, food_position)
        assert result is True
        
        # Test collision with walls
        result = Collision.check_collision_with_walls(
            snake_head, 
            screen_width=800, 
            screen_height=600, 
            cell_size=20
        )
        assert result is False  # Within bounds
        
        # Test collision with self (simple case)
        snake_body = [(100, 100), (80, 100), (60, 100)]
        result = Collision.check_collision_with_self(snake_body)
        assert result is False  # No collision
        
        # Test collision with self (with collision)
        snake_body_with_collision = [(100, 100), (80, 100), (100, 100)]
        result = Collision.check_collision_with_self(snake_body_with_collision)
        assert result is True  # Head collides with body
        
    finally:
        pygame.quit()


def test_runtime_wiring():
    """Test that all modules can be imported and connected correctly."""
    # This test ensures that the imports work and basic wiring is correct
    
    # Import all modules mentioned in the design
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify that they can be instantiated
    game = Game()
    snake = Snake(initial_position=(100, 100))
    food = Food(screen_width=800, screen_height=600)
    collision = Collision()
    
    # Verify that they have expected methods
    assert hasattr(game, 'run_game')
    assert hasattr(snake, 'move')
    assert hasattr(snake, 'change_direction')
    assert hasattr(snake, 'grow')
    assert hasattr(food, 'generate_food')
    assert hasattr(collision, 'check_collision_with_food')
    assert hasattr(collision, 'check_collision_with_walls')
    assert hasattr(collision, 'check_collision_with_self')
    
    # Verify that the game can be created
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_core_rule():
    """Test one small core rule: snake grows when it eats food."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a game instance
        game = Game()
        
        # Set up a scenario where snake should eat food
        # Place snake at a position that would collide with food
        game._snake.set_head((0, 0))  # Set snake head to origin
        game._food.set_eaten(False)  # Make sure food isn't eaten
        game._food._position = (0, 0)  # Place food at same position as snake head
        
        # Simulate the collision detection logic
        snake_head = game._snake.get_head()
        food_position = game._food.get_position()
        
        # Check if collision occurs
        collision_occurred = Collision.check_collision_with_food(
            snake_head, 
            food_position
        )
        assert collision_occurred is True
        
        # Check if snake grows after eating food
        initial_length = game._snake.get_length()
        
        # Simulate eating food
        game._snake.grow()
        
        new_length = game._snake.get_length()
        assert new_length == initial_length + 1
        
    finally:
        pygame.quit()