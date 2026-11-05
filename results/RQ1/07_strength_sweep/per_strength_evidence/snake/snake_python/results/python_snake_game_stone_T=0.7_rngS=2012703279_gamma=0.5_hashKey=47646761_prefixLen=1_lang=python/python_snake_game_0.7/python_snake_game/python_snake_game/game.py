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
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, user input, and the interaction
    between the snake, food, and collision detection systems.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            initial_speed: Initial game speed (frames per second)
        """
        # Game window settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.initial_speed = initial_speed
        
        # Game grid settings
        self.grid_width = grid_width
        self.grid_height = grid_height
        
        # Game state
        self.running = False
        self.score = 0
        self.speed = initial_speed
        
        # Initialize game entities
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                            grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def update(self) -> bool:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        
        Returns:
            True if game should continue, False if game over
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if self.collision.check_collision(self.snake, self.food):
            return False  # Game over
            
        # Check if snake ate food
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Generate new food
            self.food.generate_food()
            
            # Increase score
            self.score += 10
            
            # Increase speed slightly every 50 points
            if self.score % 50 == 0:
                self.speed = min(self.speed + 1, 20)
                
        return True
        
    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        Renders the snake, food, and score display.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw food
        food_x, food_y = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0), 
                        (food_x, food_y, self.segment_size, self.segment_size))
        
        # Draw snake
        for segment in self.snake.get_all_positions():
            pygame.draw.rect(self.screen, (0, 255, 0),
                           (segment[0], segment[1], self.segment_size, self.segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input,
        updating game state, and rendering the display until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle input
            self.handle_input()
            
            # Update game state
            if not self.update():
                break  # Game over
                
            # Draw everything
            self.draw()
            
            # Control game speed
            self.clock.tick(self.speed)
            
        # Game ended - show final score
        font = pygame.font.Font(None, 72)
        game_over_text = font.render("Game Over", True, (255, 255, 255))
        score_text = font.render(f"Final Score: {self.score}", True, (255, 255, 255))
        
        # Center text on screen
        game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
        score_rect = score_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
        
        # Draw text
        self.screen.blit(game_over_text, game_over_rect)
        self.screen.blit(score_text, score_rect)
        pygame.display.flip()
        
        # Wait for a moment before quitting
        pygame.time.wait(3000)