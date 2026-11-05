"""
Game orchestration module for the Snake Game.

This module implements the main game lifecycle and coordinates
the interaction between the snake, food, and collision detection.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game state.
    
    This class handles the game's main execution flow, including
    input processing, game updates, and rendering.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified screen dimensions and segment size.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self.running = True
        
        # Initial food placement
        self.food.generate_food(self.snake.get_all_positions())
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                
                if event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS for consistent gameplay
        
        return "game_over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self.snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self.snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self.snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self.snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Get current game state
        snake_head = self.snake.get_head_position()
        snake_positions = self.snake.get_all_positions()
        food_position = self.food.get_position()
        
        # Check for collisions
        collisions = self.collision.check_collision(
            snake_head, food_position, snake_positions)
        
        # Handle food collection
        if collisions["food"]:
            self.snake.grow()
            self.food.mark_as_eaten()
            self.score += 1
        
        # Generate new food if needed
        if self.food.is_eaten:
            self.food.generate_food(snake_positions)
        
        # Check for game over conditions
        if collisions["self"] or collisions["boundary"]:
            self.running = False
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self.snake.get_all_positions():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        if not self.food.is_eaten:
            food_pos = self.food.get_position()
            pygame.draw.rect(
                self.screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
            )
        
        # Update display
        pygame.display.flip()