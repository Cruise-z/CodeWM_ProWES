"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, updates game objects, and handles
    the main game loop execution.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each grid segment in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game objects
        self.snake = Snake((segment_size, segment_size), segment_size)
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        self.collision = Collision(self.grid_width, self.grid_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method initializes the game state, handles user input,
        updates game objects, and renders the game screen.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        # Initialize game state
        self.running = True
        self.score = 0
        self.game_over = False
        
        # Initial food generation
        self.food.generate_food(self.snake.get_segments())
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            if not self.game_over:
                # Update game state
                self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Return game result
        if self.game_over:
            return "lose"
        else:
            return "win"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        # Map keys to directions
        key_directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in key_directions:
            self.snake.change_direction(key_directions[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption logic.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_pos = self.snake.head
        segments = self.snake.get_segments()
        food_pos = self.food.get_position()
        
        # Wall collision
        if self.collision.check_wall_collision(head_pos):
            self.game_over = True
            return
        
        # Self collision
        if self.collision.check_self_collision(head_pos, segments):
            self.game_over = True
            return
        
        # Food collision
        if self.collision.check_food_collision(head_pos, food_pos):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food(segments)
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method clears the screen and draws all game elements.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Update display
        pygame.display.flip()