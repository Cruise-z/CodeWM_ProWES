"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages the interaction
between game entities like Snake, Food, and Collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game loop, input handling, rendering, and
    coordination between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize the Game with default settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            initial_snake_position: Starting position of the snake (x, y)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.initial_snake_position = initial_snake_position
        
        # Initialize game entities
        self.snake = Snake(initial_snake_position)
        self.food = Food()
        self.collision = Collision()
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Setup pygame
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's movement direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        
        This method handles snake movement, food generation, and collision detection.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collisions = Collision.check_all_collisions(
            self.snake, self.food, self.screen_width, self.screen_height
        )
        
        # Handle food collision
        if collisions['food']:
            self.snake.grow()
            self.score += 10
            self.food.mark_as_eaten()
            
        # Generate new food if needed
        if self.food.is_eaten():
            self.food.generate_food(
                self.screen_width, 
                self.screen_height, 
                self.snake.segments
            )
            
        # Handle game over conditions
        if collisions['boundary'] or collisions['self']:
            self.game_over = True
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score onto the game window.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
            
        # Draw food
        if not self.food.is_eaten():
            pygame.draw.rect(
                self.screen, 
                (255, 0, 0),  # Red color
                pygame.Rect(self.food.position[0], self.food.position[1], 20, 20)
            )
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game flow, handling input, updating state, and rendering.
        
        Returns:
            A string indicating the outcome of the game ("game_over" or "quit")
        """
        running = True
        
        while running and not self.game_over:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render graphics
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Handle game over
        if self.game_over:
            # Display game over message
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            
            # Draw game over message
            self.screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait for a moment before quitting
            pygame.time.wait(2000)
            
        # Return game outcome
        return "game_over" if self.game_over else "quit"