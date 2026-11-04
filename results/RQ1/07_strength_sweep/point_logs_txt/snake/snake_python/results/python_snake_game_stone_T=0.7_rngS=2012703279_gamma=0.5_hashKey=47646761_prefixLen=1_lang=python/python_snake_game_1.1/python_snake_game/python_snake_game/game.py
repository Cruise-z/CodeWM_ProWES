"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities like Snake, Food, and Collision.
"""

import pygame
from typing import Tuple, List
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input, updates
    game objects, and renders the game to the screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell in pixels
        """
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Create game objects
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=screen_width // segment_size,
            grid_height=screen_height // segment_size,
            segment_size=segment_size
        )
        self.collision = Collision(
            screen_width=screen_width,
            screen_height=screen_height,
            segment_size=segment_size
        )
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Create Pygame window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_input(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input to change snake direction and quit the game.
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
                elif event.key == pygame.K_ESCAPE:
                    self.running = False
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection,
        and food generation when necessary.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_pos = self.snake.head
        body_segments = self.snake.body
        
        # Check wall collision
        if self.collision.check_wall_collision(head_pos):
            self.running = False
            return
            
        # Check self collision
        if self.collision.check_self_collision(head_pos, body_segments):
            self.running = False
            return
            
        # Check food collision
        food_pos = self.food.get_position()
        if self.collision.check_food_collision(head_pos, food_pos):
            # Grow snake and increase score
            self.snake.grow()
            self.score += 1
            
            # Generate new food position
            snake_segments = self.snake.get_segments()
            self.food.generate_food(snake_segments)
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score on the game window.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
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
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow, handling input, updating state,
        rendering graphics, and managing game timing.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self.running = True
        
        while self.running:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Return game result
        if not self.running:
            return "game_over"
        else:
            return "quit"