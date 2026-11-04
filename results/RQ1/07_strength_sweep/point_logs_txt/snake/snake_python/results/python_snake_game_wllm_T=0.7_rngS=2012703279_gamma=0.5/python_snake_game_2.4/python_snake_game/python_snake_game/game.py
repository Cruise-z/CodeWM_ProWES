"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game flow.
    
    This class manages the game state, handles user input,
    updates game objects, and renders the game screen.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize the game with screen and grid dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
        """
        # Screen settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Grid settings
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = 20
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Initialize Pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Create game objects
        self.snake = Snake(
            initial_position=(grid_width // 2 * self.segment_size, 
                             grid_height // 2 * self.segment_size),
            segment_size=self.segment_size
        )
        self.food = Food(grid_width, grid_height, self.segment_size)
        
        # Font for score display
        self.font = pygame.font.Font(None, 36)

    def handle_input(self) -> None:
        """
        Handle keyboard input for controlling the snake.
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
        Update game state including snake movement and collision checking.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (Collision.check_snake_boundary_collision(self.snake, self.screen_width, self.screen_height) or
            Collision.check_snake_self_collision(self.snake)):
            self.game_over = True
            return
        
        # Check if snake ate food
        if Collision.check_snake_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10

    def render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            segment_rect = self.snake.get_rect(segment)
            pygame.draw.rect(self.screen, (0, 255, 0), segment_rect)
        
        # Draw food
        food_rect = self.food.get_rect()
        pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
        
        # Draw score
        score_text = self.font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_text = self.font.render("Game Over! Press Q to quit.", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        
        # Update the display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        """
        running = True
        while running:
            self.handle_input()
            
            # Handle quit key press during game over
            keys = pygame.key.get_pressed()
            if self.game_over and keys[pygame.K_q]:
                running = False
                
            self.update()
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS