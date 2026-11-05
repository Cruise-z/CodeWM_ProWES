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
    Main game class that orchestrates the game flow.
    
    This class manages the game state, handles user input, updates game objects,
    and renders the game display.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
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
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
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
    
    def update(self) -> None:
        """
        Update game state including snake movement and collision detection.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get current snake segments for collision checking
        snake_segments = self.snake.get_segments()
        snake_head = self.snake.head
        
        # Check for collisions
        collision_results = self.collision.check_collision(
            snake_head=snake_head,
            snake_segments=snake_segments,
            food_position=self.food.get_position()
        )
        
        # Handle collisions
        if collision_results["self_collision"] or collision_results["boundary_collision"]:
            self.game_over = True
        elif collision_results["food_collision"]:
            # Snake ate food
            self.snake.grow()
            self.score += 1
            self.food.consume()
            # Generate new food
            self.food.generate_food(snake_segments)
    
    def render(self) -> None:
        """
        Render the game state to the screen.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        if not self.food.is_eaten():
            food_pos = self.food.get_position()
            pygame.draw.rect(
                self.screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        """
        running = True
        
        # Generate initial food
        self.food.generate_food(self.snake.get_segments())
        
        while running and not self.game_over:
            # Handle input events
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render the game
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Game over - show final score
        if self.game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            score_text = font.render(f"Final Score: {self.score}", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 50))
            score_rect = score_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 50))
            
            # Draw text
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(score_text, score_rect)
            pygame.display.flip()
            
            # Wait for a moment before quitting
            pygame.time.wait(3000)
        
        # Clean up
        pygame.quit()