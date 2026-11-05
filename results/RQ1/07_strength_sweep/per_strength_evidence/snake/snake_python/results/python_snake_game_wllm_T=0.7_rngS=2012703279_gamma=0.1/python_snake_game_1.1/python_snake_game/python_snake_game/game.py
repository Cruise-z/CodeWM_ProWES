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
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game over conditions.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30, 
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Game grid dimensions
        self.grid_width = grid_width
        self.grid_height = grid_height
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size, grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
        # Pygame setup
        self.screen = None
        self.clock = None
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the game window, and runs the game loop
        until the game ends or user exits.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        # Initialize pygame
        pygame.init()
        
        # Setup display
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Setup clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Mark game as running
        self.running = True
        
        # Main game loop
        while self.running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render game
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Cleanup
        pygame.quit()
        
        # Return game result
        return "lose" if self.game_over else "win"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change snake direction if valid key pressed
        if key in directions:
            self.snake.change_direction(directions[key])
    
    def _update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
        
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.head
        food_position = self.food.get_position()
        
        # Check wall collision
        if self.collision.check_wall_collision(snake_head):
            self.game_over = True
            return
        
        # Check self collision
        if self.collision.check_self_collision(snake_head, self.snake.get_positions()):
            self.game_over = True
            return
        
        # Check food collision
        if self.collision.check_collision(snake_head, food_position):
            # Grow snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_positions():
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
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self.score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self.game_over
    
    def is_running(self) -> bool:
        """
        Check if the game is currently running.
        
        Returns:
            True if the game is running, False otherwise
        """
        return self.running