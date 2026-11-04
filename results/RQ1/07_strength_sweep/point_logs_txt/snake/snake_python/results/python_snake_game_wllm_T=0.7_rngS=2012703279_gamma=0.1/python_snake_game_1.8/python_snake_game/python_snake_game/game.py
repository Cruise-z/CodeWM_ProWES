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
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, including the snake, food, and collision
    detection. It handles the game loop and updates the game state accordingly.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake and food segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=self.grid_width,
            grid_height=self.grid_height,
            segment_size=segment_size
        )
        self.collision = Collision(
            screen_width=screen_width,
            screen_height=screen_height,
            segment_size=segment_size
        )
        
        # Game state variables
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
        # Set up the display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
    
    def handle_events(self) -> None:
        """
        Handle pygame events such as keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for direction changes
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get current snake head position
        snake_head = self.snake.head
        
        # Check for food collision
        if self.collision.check_food_collision(snake_head, self.food.get_position()):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(snake_head):
            self.game_over = True
            
        # Check for self collision
        if self.collision.check_self_collision(snake_head, self.snake.get_positions()):
            self.game_over = True
    
    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_positions():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method continuously handles events, updates game state,
        and renders the game until the game is over.
        """
        running = True
        
        while running and not self.game_over:
            # Handle events
            self.handle_events()
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Display game over message
        if self.game_over:
            font = pygame.font.Font(None, 36)
            text = font.render(f"Game Over! Score: {self.score}", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(text, text_rect)
            pygame.display.flip()
            
            # Wait for a bit before quitting
            pygame.time.wait(3000)
        
        # Clean up
        pygame.quit()