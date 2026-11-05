"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and renders the game screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(segment_size=segment_size)
        self.collision = Collision()
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Initialize Pygame display
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        
        # Clock for controlling game speed
        self.clock = pygame.time.Clock()
        
        # Font for displaying score
        self.font = pygame.font.Font(None, 36)
    
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        This method processes keyboard events to change the snake's movement
        direction while preventing 180-degree turns.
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
        Update game state for one frame.
        
        This method handles snake movement, collision detection, and food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        boundary_collision = self.collision.check_snake_boundary_collision(
            self.snake, self.screen_width, self.screen_height
        )
        self.game_over = boundary_collision
        
        if not self.game_over:
            # Check for self collision
            self.game_over = self.collision.check_snake_self_collision(self.snake)
            
            # Check for food collision
            food_collision = self.collision.check_snake_food_collision(
                self.snake, self.food
            )
            
            if food_collision:
                # Grow snake and generate new food
                self.snake.grow()
                self.score += 10
                self.food.generate_food(
                    self.screen_width, 
                    self.screen_height, 
                    self.snake.segments
                )
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method draws the snake, food, and score onto the game window.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        if not self.food.is_eaten():
            pygame.draw.rect(
                self.screen, 
                (255, 0, 0),  # Red color
                pygame.Rect(self.food.position[0], self.food.position[1], 
                          self.segment_size, self.segment_size)
            )
        
        # Draw score
        score_text = self.font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input, updating
        game state, and rendering the display at a consistent frame rate.
        """
        # Generate initial food
        self.food.generate_food(
            self.screen_width, 
            self.screen_height, 
            self.snake.segments
        )
        
        # Main game loop
        while not self.game_over:
            self.handle_input()
            self.update()
            self.render()
            
            # Control game speed (60 FPS)
            self.clock.tick(60)
        
        # Show game over message
        self.screen.fill((0, 0, 0))
        game_over_text = self.font.render("Game Over! Press ESC to quit.", True, (255, 255, 255))
        self.screen.blit(game_over_text, (self.screen_width//2 - 150, self.screen_height//2))
        pygame.display.flip()
        
        # Wait for ESC key press to exit
        waiting = True
        while waiting:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    waiting = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        waiting = False